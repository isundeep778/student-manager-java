import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Stores records in memory and persists changes to a UTF-8 tab-separated file. */
public final class StudentRepository {
    private final Path file;
    private Map<Integer, Student> students = new LinkedHashMap<>();

    public StudentRepository(Path file) throws IOException {
        this.file = file.toAbsolutePath();
        if (!Files.exists(this.file)) return;
        int lineNumber = 0;
        for (String line : Files.readAllLines(this.file, StandardCharsets.UTF_8)) {
            lineNumber++;
            try {
                String[] fields = line.split("\t", -1);
                if (fields.length != 4) throw new IllegalArgumentException("Expected four fields");
                Student student = new Student(Integer.parseInt(fields[0]), fields[1], fields[2], Double.parseDouble(fields[3]));
                if (students.putIfAbsent(student.getId(), student) != null)
                    throw new IllegalArgumentException("Duplicate ID");
            } catch (IllegalArgumentException e) {
                throw new IOException("Invalid record on line " + lineNumber + ": " + e.getMessage(), e);
            }
        }
    }

    public Optional<Student> find(int id) { return Optional.ofNullable(students.get(id)); }

    public List<Student> list() {
        List<Student> result = new ArrayList<>(students.values());
        result.sort(Comparator.comparingInt(Student::getId));
        return result;
    }

    public void add(Student student) throws IOException {
        if (students.containsKey(student.getId())) throw new IllegalArgumentException("ID already exists.");
        Map<Integer, Student> next = new LinkedHashMap<>(students);
        next.put(student.getId(), student);
        save(next);
    }

    public void update(Student student) throws IOException {
        if (!students.containsKey(student.getId())) throw new IllegalArgumentException("Student not found.");
        Map<Integer, Student> next = new LinkedHashMap<>(students);
        next.put(student.getId(), student);
        save(next);
    }

    public void delete(int id) throws IOException {
        if (!students.containsKey(id)) throw new IllegalArgumentException("Student not found.");
        Map<Integer, Student> next = new LinkedHashMap<>(students);
        next.remove(id);
        save(next);
    }

    private void save(Map<Integer, Student> next) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Student s : next.values())
            lines.add(s.getId() + "\t" + s.getName() + "\t" + s.getCourse() + "\t" + s.getCgpa());
        Files.createDirectories(file.getParent());
        Path temp = Files.createTempFile(file.getParent(), "students-", ".tmp");
        try {
            Files.write(temp, lines, StandardCharsets.UTF_8);
            try {
                Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
            }
            students = next;
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.Scanner;

/** Console menu for managing student records. */
public final class Main {
    public static void main(String[] args) {
        try {
            StudentRepository repository = new StudentRepository(Paths.get("data", "students.tsv"));
            try (Scanner input = new Scanner(System.in)) {
                while (true) {
                    System.out.println("\n1. Add  2. List  3. Search  4. Update  5. Delete  0. Exit");
                    String choice = read(input, "Choose: ");
                    try {
                        switch (choice) {
                            case "1":
                                repository.add(readStudent(input, readId(input)));
                                System.out.println("Student added.");
                                break;
                            case "2":
                                if (repository.list().isEmpty()) System.out.println("No students yet.");
                                else repository.list().forEach(System.out::println);
                                break;
                            case "3":
                                Optional<Student> found = repository.find(readId(input));
                                System.out.println(found.map(Student::toString).orElse("Student not found."));
                                break;
                            case "4":
                                int updateId = readId(input);
                                if (!repository.find(updateId).isPresent()) {
                                    System.out.println("Student not found.");
                                    break;
                                }
                                repository.update(readStudent(input, updateId));
                                System.out.println("Student updated.");
                                break;
                            case "5":
                                int deleteId = readId(input);
                                if ("yes".equalsIgnoreCase(read(input, "Type yes to delete: "))) {
                                    repository.delete(deleteId);
                                    System.out.println("Student deleted.");
                                } else System.out.println("Cancelled.");
                                break;
                            case "0": return;
                            default: System.out.println("Choose a number from the menu.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Input error: " + e.getMessage());
                    } catch (IOException e) {
                        System.out.println("Could not save: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Could not open student data: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Input closed.");
        }
    }

    private static String read(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private static int readId(Scanner input) {
        int id = Integer.parseInt(read(input, "ID: "));
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
        return id;
    }

    private static Student readStudent(Scanner input, int id) {
        String name = read(input, "Name: ");
        String course = read(input, "Course: ");
        double cgpa = Double.parseDouble(read(input, "CGPA (0-10): "));
        return new Student(id, name, course, cgpa);
    }
}

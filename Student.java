/** A student record. Immutable so updates cannot accidentally change its ID. */
public final class Student {
    private final int id;
    private final String name;
    private final String course;
    private final double cgpa;

    public Student(int id, String name, String course, double cgpa) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
        this.id = id;
        this.name = cleanText(name, "Name");
        this.course = cleanText(course, "Course");
        if (!Double.isFinite(cgpa) || cgpa < 0 || cgpa > 10)
            throw new IllegalArgumentException("CGPA must be between 0 and 10.");
        this.cgpa = cgpa;
    }

    private static String cleanText(String value, String label) {
        if (value == null || value.trim().isEmpty() || value.contains("\t") || value.contains("\n") || value.contains("\r"))
            throw new IllegalArgumentException(label + " must be nonempty and contain no tabs or line breaks.");
        return value.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getCgpa() { return cgpa; }

    @Override public String toString() {
        return String.format(java.util.Locale.ROOT, "ID: %d | Name: %s | Course: %s | CGPA: %.2f", id, name, course, cgpa);
    }
}

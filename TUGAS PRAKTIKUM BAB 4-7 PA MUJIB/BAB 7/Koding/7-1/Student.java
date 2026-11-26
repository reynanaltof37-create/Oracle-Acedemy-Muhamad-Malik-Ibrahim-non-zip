public class Student {
    private String name;
    private int credit;
    private double gpa;
    private double qualityPoints;

    // Constructor
    public Student(String name, int credit, double qualityPoints) {
        this.name = name;
        this.credit = credit;
        this.qualityPoints = qualityPoints;
        this.gpa = credit > 0 ? qualityPoints / credit : 0;
    }

    // Method menghitung IPK
    public double getGPA() {
        return gpa;
    }

    // Method memperbarui kredit dan poin mutu
    public void addCredits(int credit, double qualityPoints) {
        this.credit += credit;
        this.qualityPoints += qualityPoints;

        if (this.credit > 0) {
            this.gpa = this.qualityPoints / this.credit;
        }
    }

    // Main method
    public static void main(String[] args) {
        Student student = new Student("Malik", 20, 70);

        System.out.println("Nama: " + student.name);
        System.out.println("IPK awal: " + student.getGPA());

        student.addCredits(4, 16);

        System.out.println("IPK setelah penambahan kredit: "
                + student.getGPA());
    }
}
import java.util.Date;

public class TestStudent {

    public static void main(String[] args) {

        Student student = new Student(
            "Malik",
            "Ibrahim",
            "Putra",
            new Date(2008 - 1900, 5, 15),
            "240001",
            "Informatika",
            "Sarjana",
            2028
        );

        String[] grades = {"A", "B+", "A-", "B"};

        student.calculateGPA(grades);

        System.out.println("===== DATA MAHASISWA =====");
        System.out.println("Nama: " + student.getName());
        System.out.println("NIM: " + student.getNim());
        System.out.println("Jurusan: " + student.getMajor());
        System.out.println("Gelar: " + student.getDegree());
        System.out.println("Tahun Kelulusan: "
                + student.getExpectedGraduationYear());
        System.out.println("IP: " + student.getGpa());

        student.setMajor("Cyber Security");

        System.out.println("\n===== SETELAH PERUBAHAN =====");
        System.out.println("Jurusan: " + student.getMajor());
    }
}
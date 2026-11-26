public class MainClassStudentUpdate {
    public static void main(String[] args) {

        // Membuat tiga objek Student
        Student student1 = new Student("Mary Jones", 14, 46);
        Student student2 = new Student("John Stiner", 60, 173);
        Student student3 = new Student("Ari Samala", 31, 69);

        // Menampilkan IPK Ari sebelum penambahan
        System.out.println("IPK Ari Samala sebelum penambahan: "
                + student3.getGPA());

        // Menambahkan 13 kredit dan 52 poin mutu
        student3.addCredits(13, 52);

        // Menampilkan IPK Ari setelah penambahan
        System.out.println("IPK Ari Samala setelah penambahan: "
                + student3.getGPA());
    }
}
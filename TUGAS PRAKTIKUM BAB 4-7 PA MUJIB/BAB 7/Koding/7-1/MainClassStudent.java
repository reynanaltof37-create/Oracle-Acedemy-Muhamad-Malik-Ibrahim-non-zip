public class MainClassStudent {
    public static void main(String[] args) {

        // Membuat tiga objek Student
        Student student1 = new Student("Mary Jones", 14, 46);
        Student student2 = new Student("John Stiner", 60, 173);
        Student student3 = new Student("Ari Samala", 31, 69);

        // Menampilkan data dan IPK masing-masing mahasiswa
        System.out.println("Nama: Mary Jones");
        System.out.println("IPK: " + student1.getGPA());

        System.out.println("\nNama: John Stiner");
        System.out.println("IPK: " + student2.getGPA());

        System.out.println("\nNama: Ari Samala");
        System.out.println("IPK: " + student3.getGPA());
    }
}
package Koding.Animal;

public class MainClassAnimal {
    public static void main(String[] args) {

        // Membuat dua objek Animal
        Animal animal1 = new Animal();
        Animal animal2 = new Animal(60, 5, 10);

        // Menampilkan kecepatan masing-masing hewan
        System.out.println("Animal #1 memiliki kecepatan "
                + animal1.getSpeed());

        System.out.println("Animal #2 memiliki kecepatan "
                + animal2.getSpeed());
    }
}
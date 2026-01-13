public class Main {
    public static void main(String[] args) {

        Pet pet1 = new Pet(0, "Buddy", "Dog", 3, false);
        Pet pet2 = new Pet(0, "Kitty", "Cat", 2, false);

        // CREATE
        PetRepository.addPet(pet1);
        PetRepository.addPet(pet2);

        // READ
        System.out.println("All pets:");
        PetRepository.getAllPets();

        // UPDATE
        PetRepository.adoptPet(1);

        // DELETE
        PetRepository.deletePet(2);

        // READ после изменений
        System.out.println("After update/delete:");
        PetRepository.getAllPets();
    }
}

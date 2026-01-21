import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);
    private final static shower petMachine = new shower();

    public static void main(String[] args) {
        scanner.useDelimiter("\\n");

        var option = -1;

        do {
            IO.println("Choose an option: ");
            IO.println("1 - Put a pet into the machine");
            IO.println("2 - Fill the machine with water");
            IO.println("3 - Fill the machine with shampoo");
            IO.println("4 - Verify the machine water amount");
            IO.println("5 - Verify the machine shampoo amount");
            IO.println("6 - Verify if there´s a pet in the machine already");
            IO.println("7 - Give the pet a bath");
            IO.println("8 - Take the pet off from the machine");
            IO.println("9 - Clean the machine");
            IO.println("0 - Exit");
            option = scanner.nextInt();

            switch (option) {

                case 1 -> setPetInPetMachine();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> checkIfHasPetInMachine();
                case 7 -> petMachine.takeAShower();
                case 8 -> petMachine.removePet();
                case 9 -> petMachine.wash();
                case 0 -> System.exit(0);

                default -> IO.println("Invalid option...");
            }
        } while (option != 0);
    }

    private static void setWater(){
        IO.println("Trying to fill the machine with water");
        petMachine.addWater();
    }

    private static void setShampoo(){
        IO.println("Trying to fill the machine with shampoo");
        petMachine.addShampoo();
    }

    private static void verifyWater(){
        var amount = petMachine.getWater();
        IO.println("The machine is filled with " + amount + " water litter(s)");
    }

    private static void verifyShampoo(){
        var amount = petMachine.getShampoo();
        IO.println("The machine is filled with " + amount + " shampoo litter(s)");
    }

    private static void checkIfHasPetInMachine(){
        var hasPet = petMachine.hasPet();
        IO.println(hasPet ? "There´s a pet in the machine" : "There´s no pet in the machine");
    }

    public static void setPetInPetMachine() {
        if(petMachine.hasPet()) {
            IO.println("There's a pet in the machine right now");
            return;
        }
        var name = "";
        while (name.isEmpty()){
            System.out.println("Inform the pet name");
            name = scanner.next();
        }
        var pet = new pet(name);
        petMachine.setPet(pet);
    }

}


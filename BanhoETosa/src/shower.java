public class shower {

    private boolean clean = true;

    private int water = 30;
    private int shampoo = 6;
    private pet Pet;

    public void takeAShower(){
        if (this.Pet == null){
            System.out.println("Put a pet in the bath machine");
            return;
        }
        if(this.water < 10 || this.shampoo < 2){
            IO.println("The machine is out of resource, fill it!");
            return;
        }
        this.water -= 10;
        this.shampoo -= 2;
        Pet.setClean(true);
        System.out.println("The pet: " + Pet.getName() + " is cleaned");

    }

    public void addWater(){
        if (water == 30){
            System.out.println("Machine water capacity is full");
            return;
        }

        water += 10;
    }
    public void addShampoo(){
        if (shampoo == 6){
            System.out.println("Machine shampoo capacity is full");
            return;
        }

        shampoo += 2;
    }

    public int getWater(){
        return water;
    }

    public int getShampoo(){
        return shampoo;
    }

    public boolean hasPet(){
        return Pet != null;
    }

    public void setPet(pet Pet){
        if(!this.clean){
            IO.println("The machine is dirty, for put the pet into it, it needs to be cleaned");
            return;
        }

        this.Pet = Pet;
        System.out.println("The pet " + Pet.getName() + " was placed in machine");
    }
    public void removePet(){

        this.clean = !this.Pet.isClean();
        System.out.println("The pet " + this.Pet.getName() + " was removed from the machine");
        this.Pet = null;
    }
    public void wash(){

        if(this.water < 10 || this.shampoo < 2){
            IO.println("The machine is out of resource, fill it!");
            return;
        }
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.println("The machine is cleaned");

    }
}

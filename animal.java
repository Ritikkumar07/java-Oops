public class animal {
    public void makeSound(String sound , String sound2){
        System.out.println("Animal makes sound: " + sound + " " + sound2);
    }
    public static void main(String[] args) {
        animal animal = new animal();
        animal.makeSound("Roar", "Growl");
        animal.eat("grass", 5);
    }

    public void eat(String name,int quantity)
    {
        System.out.println("Animal eats " + name +" and " + quantity + " kg of food");
    }
    
}

abstract class animal{
   
    void eat(){   //normal method
        System.out.println("eating...");
    }
     abstract void makeSound(); //abstract method (no body)
     
}

class dog extends animal{
    @Override
    void makeSound(){
        System.out.println("Barking...");
    }
}

public class abstraction {
    public static void main(String[] args) {
        animal obj = new dog();
      obj.makeSound();
      obj.eat();
        
    } 
}

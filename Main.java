interface car{
    abstract void model();
}

class tesla implements car{
    @Override
    public void model(){
        System.out.println("Model S");
    }

}
 class ford implements car{
    @Override
    public void model(){
        System.out.println("Mustang");
    }
 }

  class BMW implements car{
    @Override
    public void model(){
        System.out.println("BMW X5");
    }
 }


public class Main {
    public static void main(String[] args) {
        car obj = new tesla();
        car obj1 = new ford();
        car obj2 = new BMW();
        
        obj.model();
        obj1.model();
        obj2.model();
    }
    
}

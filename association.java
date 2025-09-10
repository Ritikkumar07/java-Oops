
// Association using Direct Reference Variables

class car{ 
    String color = "red"; 
    String model = "Toyota";
    
    void drive(){
        System.out.println("driving "+color+" "+model); // printing car properties
    }

}

class driver{ 
    String name;
    int age;
    
    car car1 = new car(); // creating object of car class inside driver class
    // initializing car object properties

    void drivername(String name, int age){
        this.name = name;
        this.age = age;
        System.out.println("driver name is "+name+" age is "+age); // printing driver properties
        car1.drive(); // calling method of car class
    }

}

public class association {
    public static void main(String[] args) {
        driver d1 = new driver(); // creating object of driver class
        d1.drivername("John", 25);// calling method of driver class

    }
    
}

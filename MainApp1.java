// Demonstration of Dependency Injection using Setter Injection in Java

class Processor
{
    void startProcessor()
    {
        System.out.println("Processor starts processing.");
    }
}

class Laptop
{
    // HAS-A relationship: Laptop has a Processor
    private Processor processor;

    // Setter Injection: Injecting dependency through setter method
    public void setProcessor(Processor processor)
    {
        this.processor = processor;
    }

    void startLaptop()
    {
        processor.startProcessor();
        System.out.println("Laptop starts.");
    }
}

public class MainApp1
{
    public static void main(String[] args)
    {
        // Create the dependency
        Processor processor = new Processor();

        // Create the dependent object
        Laptop myLaptop = new Laptop();

        // Inject the dependency using setter
        myLaptop.setProcessor(processor);

        // Use the dependent object
        myLaptop.startLaptop();
        
    }
}
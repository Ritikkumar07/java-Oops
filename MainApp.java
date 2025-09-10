//association using constructor injection

class Engine
{
    void startEngine()
    {
        System.out.println("Engine starts.");
    }
}

class Car
{
    // HAS-A relationship: Car has an Engine
    private Engine engine;

    // Constructor Injection: Engine is provided from outside
    Car(Engine engine)
    {
        this.engine = engine;
    }

    void startCar()
    {
        engine.startEngine();  // Car uses Engine to start
        System.out.println("Car starts.");
    }
}

public class MainApp
{
    public static void main(String[] args)
    {
        // create the dependency
        Engine engine = new Engine();
        // inject it into Car
        Car myCar = new Car(engine);
        myCar.startCar();
    }
}

class calculator{
    int num1;
    int num2;
    public void add(){
        System.out.println("Addition: " + (num1 + num2));
    }
    public void subtract(){
        System.out.println("Subtraction: " + (num1 - num2));
    }
    public void multiply(){
        System.out.println("Multiplication: " + (num1 * num2));
    }
    public void divide(){
        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("Division by zero error");
        }
    }
}

public  class simplecalculator{
    public static void main(String[] args) {
        calculator calc =new calculator();
        calc.num1=20;
        calc.num2=10;
        calc.add();
        calc.subtract();
        calc.multiply();
        calc.divide();
    }
}
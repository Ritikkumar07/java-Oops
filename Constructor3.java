
// parameterized constructor

public class Constructor3
{
    int rollno;
    String name;
    
    public Constructor3( int rn, String n)
    {
        rollno = rn;
        name = n;
    } 
    

    public static void main(String[] args) {
         Constructor3 obj = new Constructor3(50, "John"); //first way to call constructor
        // new Constructor3(5, "John"); //second way to call constructor
        System.out.println("Roll no: " + obj.rollno + " Student name: " + obj.name);

        Constructor3 obj2 = new Constructor3(3, "riitk"); //first way to call constructor
        // new Constructor3(5, "John"); //second way to call constructor
        System.out.println("Roll no: " + obj2.rollno + " Student name: " + obj2.name);
    }
} 
public class classroom {
    int students;
    String teacher;

    public void conductClass(String name) {
        System.out.println("Allocated classroom " + name + "----------");
        System.out.println("Class is being conducted by " + teacher );
        System.out.println("Number of students: " + students);
    }
    public static void main(String[] args) {
        classroom myClass = new classroom();
        myClass.students = 50;
        myClass.teacher = "Mr. Smith";
        myClass.conductClass("Room A"   );


        classroom anotherClass = new classroom();
        anotherClass.students = 30;
        anotherClass.teacher = "Ms. Johnson";
        anotherClass.conductClass("Room B");
    }
}

public class Student {
    String name;
    int roll_no;
    
    // default constructor
    public Student() {
    }
    public Student(String name, int roll_no) {
        this.name = name;
        this.roll_no = roll_no;
    }
     public void display() {
        System.out.println("Student name: " + name);
        System.out.println("Roll no: " + roll_no);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.roll_no = 2;
        s.name = "John";
        s.display();
    }
}

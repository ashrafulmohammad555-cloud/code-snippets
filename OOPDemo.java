// Simple OOP Example

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Student Name: " + name);
    }
}

public class OOPDemo {
    public static void main(String[] args) {

        Student student = new Student("Ashraful");
        student.display();

    }
}

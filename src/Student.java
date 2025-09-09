public class Student {
    String name;           // state
    int rollno;            // state

    void SetName(String nm) {   // behavior
        name = nm;
    }

    void SetRollNo(int rno) {   // behavior
        rollno = rno;
    }

    void DisplayInfo() {        // behavior
        System.out.println(name + " is student with Roll number " + rollno);
    }

    public static void main(String[] args) {
        Student s1 = new Student();  // Creating object 1
        Student s2 = new Student();  // Creating object 2

        s1.SetName("John");
        s1.SetRollNo(1002);

        s2.SetName("Maria");
        s2.SetRollNo(1005);

        s1.DisplayInfo();  // Output: John is student with Roll number 1002
        s2.DisplayInfo();  // Output: Maria is student with Roll number 1005
    }
}

import school.Student;
// syntax packageName.className

// ⭐️NOTE: we can also use:
// ✨import school.*;      // It import all the classes of school package (not just Student class)

// When we are using or accessing any one of Student class
public class demo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.print();
    }
}

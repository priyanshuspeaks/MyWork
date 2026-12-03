// When we want to use more the one Studnet class 
// as name are same so we need this technique:

// When we are using or accessing multiple Student class from different package
// To avoid confusion and error we use this syntax:
public class demo2 {
    public static void main(String[] args) {
        school.Student s1 = new school.Student();
        s1.print();
        college.Student s2 = new college.Student();
        s2.print();
    }
}

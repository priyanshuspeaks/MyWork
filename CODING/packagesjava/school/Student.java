// Folder package h
// file class h
// Es school folder m jitne bhe file honge sab school package k andar belong kregi
// So es school package k andar kafi class hogi in different folder to wo sab classes milake es school package ko belong kregi

package school;

public class Student {
    // Here method is public bcoz we want to access this class in outside the package (demo.java) so have to change from default to public
    public void print(){
        System.out.println("school student");
    }

}

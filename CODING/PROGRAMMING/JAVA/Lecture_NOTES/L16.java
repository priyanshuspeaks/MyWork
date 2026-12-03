/* ============================================================================
 * LECTURE 16: ENCAPSULATION, INHERITANCE & `SUPER` (MASTER DEEP DIVE)
 * ============================================================================
 * CORE PHILOSOPHY & FIRST PRINCIPLES:
 * 1. Encapsulation (The Capsule): Binding Data (variables) and Behaviors (methods) 
 * together. CRITICAL RULE: Never allow unrestricted direct access to data. Force 
 * users to go through "gates" (methods) so you can validate their actions.
 * 2. Inheritance (The IS-A Relationship): If a Car IS-A Vehicle, it automatically 
 * inherits the Vehicle's traits. This achieves maximum Code Reusability.
 * 3. The `super` Keyword: A magical remote control that points exactly one level 
 * UP the inheritance tree to the Parent Class.
 * 4. Inheritance help in two ways: (i). Code Reusablility and (ii). support Polymorphism
 * ============================================================================
 */

// ====================================================================
// 1. ENCAPSULATION & ACCESS MODIFIERS
// ====================================================================
class BankAccount {
    
    /* * ACCESS MODIFIERS IN JAVA:
       *  Can use it for variable, method, constructer , class (Control access of these)
     * 1. private: Accessible ONLY inside this exact class. (Most strict)
     * 2. default (no keyword): Accessible anywhere within the SAME PACKAGE.
     * 3. protected: Same Package + Child Classes (Inherited class) in other packages. 
     * 4. public: Accessible everywhere. (Least strict)
     */
    
    // ENCAPSULATION STEP 1: Hide the data.
    // If this was public, anyone could write `account.balance = 1000000;`
    private double balance; 

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // ENCAPSULATION STEP 2: Provide controlled gates (mtlb validation & restrictions lga skte h) (using Getters/Setters/Actions)
    public void deposit(double amount) {
        if (amount > 0) { // Business Logic / Validation
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) { // Business Logic / Validation
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    // Read-only access (Getter). User can see the balance, but cannot manually edit it.
    public double getBalance() {
        return balance;
    }
}

class StudentTest {
    private String name;
    private int age;
    private String college;

    // First time initialise kr paye
    StudentTest(String name, int age, String college) {
        this.name = name;
        this.age = age;
        this.college = college;
    } 

    // ✨✨Method se value set krne pe humare pas control aate h data ke by applying 
    // restrictions and validation to our data when code them inside the functions:

    public void setName(String name){
        // validation -> eg: First and last name are mandatory.
        this.name = name;
    }

    public void college(String college){
        // validation -> eg: College should be real so we first check in database or internet.
        this.college = college;
    }

}

// ====================================================================
// 2. INHERITANCE & THE `SUPER` KEYWORD
// ====================================================================

// --- PARENT CLASS (Super Class) ---
class Student {
    String name;
    int age;
    String college;

    String random = "Parent random";

    Student(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("1. Parent Constructor Executed");
    }

    void printDetails() {
        System.out.print("Name: " + name + " | Age: " + age);
    }
}

// --- CHILD CLASS (Sub Class) ---
// Keyword `extends` establishes the "IS-A" relationship.
class EngineeringStudent extends Student {
    
    String branch;

    String random = "Child random";

    EngineeringStudent(String name, int age, String branch) {
        /*
         * USAGE 1: super() -> Calling the Parent Constructor.
         * Just like `this()`, `super()` MUST be the absolute first line in the constructor.
         * Logic: We pass `name` and `age` UP the chain so the parent class can 
         * handle its own variable initialization. We (child)  only handle the new `branch` variable.
         */
        
        // M#1✅: using super call parent constructer
        super(name, age); 
        // M#2 ❌: Write code again (Why i write the same code again if i directly call parent constructor - so make no scense)
        // this.name = name;
        // this.age = age;

        this.branch = branch;
        System.out.println("2. Child Constructor Executed");
    }

    /*
     * METHOD OVERRIDING & USAGE 2: super.methodName()
     * We want to print everything, but we don't want to rewrite the print logic 
     * for Name and Age. We call the parent's print method, then add our own!
     */
    void printDetails() {
        super.printDetails(); // Executes Parent's print
        System.out.println(" | Branch: " + branch); // Adds Child's specific print
    }
    
    /*
     * USAGE 3: super.variableName
     * If the child class also had a `String name;` variable (Shadowing), 
     * `this.name` would refer to the child's variable, and `super.name` 
     * would refer to the parent's variable.
     */
    void printTest(){
        System.out.println(random); // print the value of random variable of EngineeringStudent object (Child)
        System.out.println(super.random); // print value of random of parent class i.e Student class.
    }

}


public class L16 {

    // ====================================================================
    // 3. THE MULTIPLE INHERITANCE BAN (THE DIAMOND PROBLEM)
    // ====================================================================
    /*
     * INTERVIEW GOLD: Why doesn't Java support Multiple Inheritance for Classes?
     * (e.g., `class Child extends ParentA, ParentB`)
     * * THE DIAMOND PROBLEM:
     * 1. Imagine `ParentA` has a method `startEngine()`.
     * 2. Imagine `ParentB` also has a method `startEngine()`.
     * 3. `Child` inherits both.
     * 4. If we write `Child c = new Child(); c.startEngine();`
     * 5. THE JVM PANICS: "Do I run ParentA's engine or ParentB's engine?!"
     * To completely avoid this fatal Run-Time ambiguity, Java outright bans 
     * inheriting from more than one class. (This is solved later using Interfaces).
     */

    public static void main(String[] args) {

        System.out.println("--- 1. ENCAPSULATION TEST ---");
        BankAccount myAccount = new BankAccount(500);
        // myAccount.balance = 1000000; // COMPILER ERROR: balance has private access!
        
        myAccount.deposit(200);
        myAccount.withdraw(1000); // Fails validation safely!
        System.out.println("Final Balance: " + myAccount.getBalance());


        System.out.println("\n--- 2. INHERITANCE & SUPER TEST ---");
        /*
         * Notice the Flow of Control:
         * When we instantiate the Child, the Child immediately calls `super()`, 
         * jumping to the Parent constructor first, then coming back to finish 
         * the Child constructor.
         */
        EngineeringStudent enggStudent = new EngineeringStudent("Aditya", 23, "Computer Science");
        
        System.out.println("\nPrinting Details (Combining Parent and Child logic):");
        enggStudent.printDetails();

        // random checking:
        enggStudent.printTest();
    }
}
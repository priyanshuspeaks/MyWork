/* ============================================================================
 * LECTURE 17: ABSTRACTION & POLYMORPHISM (MASTER DEEP DIVE)
 * ============================================================================
 * CORE PHILOSOPHY & FIRST PRINCIPLES:
 * 1. The Reality Illusion: OOP does not simulate exact physical reality; it 
 * simulates human *perception* of reality based on BEHAVIORS. You don't need to 
 * know the combustion physics of an engine to press the gas pedal. 
 * 2. Abstraction (What vs. How): Separating *What* an object does (the command) 
 * from *How* it does it (the execution). This prevents your code from being 
 * tightly coupled to a single, rigid implementation.
 * 3. Polymorphism (Many Forms): Sending the exact same command to different 
 * objects and letting them react in their own unique way dynamically at Run-Time.
 * ============================================================================
 */

// Abstration two types:

// 1. Low level Abstraction (Hiding implementation details)
// This is automatically implemented using encapsulation for eg: when we create a object of car 
// and applied methods to it like brake(), start() etc.. than we are just dealing with the 
// object and their methods and not with actual code written inside those methods in class.
// Basically dealing with Encapsulation (private data, public methods). Example: private int balance; with getBalance() method
class Car1 {
    private int engineSpeed;
    private boolean isEngineRunning;
    
    public void accelerate() {
        // COMPLEX internal logic HIDDEN from user
        if (isEngineRunning) {
            engineSpeed += 10;
            // ... 50 more lines of complex code
        }
    }
}
// // User just calls:
// Car1 myCar = new Car1();
// myCar.accelerate();  // Doesn't know/care about internal logic

// High level Anstraction (Seperate WHAT from HOW)
// This is done using Inheritance where we will able to actually seperate What from How.
// This is discussed in detail:

// ====================================================================
// 1. HIGH-LEVEL ABSTRACTION: ABSTRACT CLASSES
// ====================================================================
/*
 * LOGIC: Abstract classes represent a "Family of Similar Objects".
 * If you have a method where you know *What* it is, but the *How* changes 
 * drastically depending on the child (e.g., Electric vs Fuel acceleration), 
 * you mark it `abstract`.
 * In simple : When we want method to only declare and not define in parent class
 * And defination ke jimedari sub class ke hogi unke specific implementation k anusar 
 * than we use abstract class. But why bcz hum particular method ko generalise na krke
 * sub class k specific tuned kr paye
 * 
 * ✨✨ CRITICAL RULE: If a class has even ONE abstract method, the entire class 
 * MUST be marked `abstract`.
 * ✨NOTE: Abstract class cannot be instantiated means As class become abstract now we can't cretae its object.
 * eg:
 * * WHY CAN'T WE WRITE `car c = new Car()`?    But we can write car c = new FuelCar();
 * If the JVM allowed `new Car()`, and you called `car.accelerate()`, the CPU 
 * would panic because there is no code block `{}` to execute. Therefore, Java 
 * outright bans instantiating Abstract Classes.
 */
abstract class Car {
    
    // Concrete Method (The 'How' is shared by the whole family)
    void start() {
        System.out.println("Generic Car starting process implemented.");
    }

    // Abstract Method (Only the 'What'. The 'How' is forced onto the children)
    abstract void accelerate(); 
}

class ElectricCar extends Car {
    // The compiler FORCES the child to implement the abstract method.
    @Override
    void accelerate() {
        System.out.println("Electric Car: Accelerating using battery & motors.");
    }
}

class FuelCar extends Car {
    @Override
    void accelerate() {
        System.out.println("Fuel Car: Accelerating using combustion engine.");
    }
}


// ====================================================================
// 2. HIGH-LEVEL ABSTRACTION: INTERFACES
// ====================================================================
/*
 * Interface is pure WHAT, means it only focus on what to implement rather than HOW
 * so there is no any method in it which have defination. And the HOW it does ko chor
 * dega uske upar jo Interface ko implement krega.
 * 
 * ✨LOGIC: Interfaces represent "Roles, Capabilities, or Contracts".
 * ✨They do NOT represent an object family. So you can't create its object.
 * They are a pure list of rules.
 * Naming Convention: Usually ends in "-able" (Flyable, Runnable).
 * 
 * Jab bhe Interface ko koi class use kregi usko each and every method ko define krna hoga
 * mtlb in other words uske pass wo sare capabilities hone chaiye.
 * 
 * ✨Interface Methods are ALWAYS: public (accessible everywhere) and abstract (no body/implementation)
 * ✨Variables in Interface are ALWAYS: pulic static final
 * 
 * ✨Any class that want to implement interface than Class should MUST Implement ALL Methods of interface.
 */
interface Flyable {
    void fly(); // Implicitly `public abstract`
}

// A class can `extend` ONE class, but `implement` MULTIPLE interfaces.
class FlyingCar extends Car implements Flyable {
    @Override
    void accelerate() {
        System.out.println("Flying Car: Accelerating on the runway.");
    }

    @Override
    public void fly() { // Must be public because Interface methods are implicitly public
        System.out.println("Flying Car: Engaging jet thrusters, lifting off!");
    }
}

/*
⭐️ Key Differences: Abstract Class vs Interface

Feature        | Abstract Class                     | Interface
-----------------------------------------------------------------------
Purpose        | Family of objects                  | Capabilities / Roles
Methods        | Abstract + Concrete methods(def)   | Only abstract (Method is public and abstract implicit)
Variables      | Normal variables                   | public static final
Inheritance    | Single inheritance only            | Multiple implementation allowed
Keyword        | extends                            | implements
Naming         | Regular names                      | Usually ends with "-able"

If child can't provide the defination of all methods than must use Abstract class (Not Interface as anyone who implekmnts it must define all the methods)

  ⭐️ Very Imp (Normal V/S Abstract class use):
  ✨ Use Normal Class When: Parent has complete implementation, children can optionally override.
  ✨ Use Abstract Class When: Method makes no sense to implement in parent. Each child MUST provide own version.
*/

/*
 * * THE MULTIPLE INHERITANCE SOLUTION:
 * Java banned Multiple Inheritance for classes (The Diamond Problem). But since 
 * interfaces only provide the *declarations* (no body), there is ZERO ambiguity 
 * for the JVM. A class can `implement` as many interfaces as it wants!
 */

// // ❌ This is ILLEGAL in Java
// class Child extends Father, Mother {  // ERROR!
//     // Which parent's method to use?
// }
// Why?
// If both Father and Mother have eyeColor() method, which one should Child inherit? This creates confusion (ambiguity).
// solutions is interface. A class can implement as many interfaces as needed!


// 👀Abstraction V/S Encapsulation
// Abstration hides the data and focuses on HOW and not WHY. (It hides the data and doesn,t secure it)
// Encapsulation gives security to the data. (Ye bus data hide nhi krta but secure bhe krta h)


// ====================================================================
// 3. POLYMORPHISM EDGE CASES (THE INTERVIEW TRAP)
// ====================================================================

// Polymorphism - When Reference type and object type is different. Eg: A a = new B();
// Poly means many and morphism means forms -> so many forms
// Why it exists? What is solves? Is solves in two ways therefore two types exists:

// eg: A person run() at 2km/h but when dog is there than same person same command (run()) but now with 5km/h

// Polymorphism are of two types :

// ⭐️1. COMPILE-TIME POLYMORPHISM (Method Overloadig):
//      ✨Same object behave /response differently on same command (stimulas) if one parameter is changed.
//      ✨Compile-time polymorphism occurs when multiple methods have the same name but different parameter lists,
//       and the method to execute is determined at compile time.
//       It completely depends on method overloading means during the compile time we will know which methoad 
//       is going to be called bcoz in main you will either call run() or run(true/flase). eg:
class Human{
    void run(){
        // Run at 2 km/h
    }
    void run (boolean isDogBehind){
        if(true){
            // Run at 5 km/h
        }
    }
}

// ⭐️2. RUN-TIME POLYMORPHISM (Method Overriding):
//     ✨Same command responds differently depending on which object executes it. The decision is made at runtime.
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}
// 🌟Why it is called Run time Polymorphism??
// Since the actual object of a subclass is created (determined) at runtime, the JVM decides which 
// overridden method to execute at runtime. Therefore it is called runtime polymorphism.
// In simple: Because the method that runs depends on the actual object created at runtime.

// ✨NOTE: Runtime polymorphism occurs because the method executed depends on the actual object created at runtime, not the reference type known at compile time.
// See here when you create: 
// Animal a = new Cat();  - > It totally depend on Animal a = ??  Here either you write new Dog(); or new Cat(); and this object creation depends on the runtime.
// a.sound(); -> Than it still print Cat meows (not : Animal makes sound). And this is known as Method Overriding.
// ✨Method overriding means a child class provides its own implementation of a method that is already defined in the parent class.
// In short: Same method name + same parameters in parent and child class, but the child class changes the behavior.


 
class Parent {
    int x = 10; // Variable
    
    static void staticMethod() { System.out.println("Parent Static"); }
    final void finalMethod() { System.out.println("Parent Final"); }
    void dynamicMethod() { System.out.println("Parent Dynamic"); }

    // ✨NOTE: because private methods are not accessible outside of the class in which they are defined, they cannot
    //  be accessed or overridden by a subclass. subclass cannot 'see' a private method from its parent class to override it.
    private void privateMethod(){
        System.out.println("Parent Private");
    }
}

class Child extends Parent {
    int x = 20; // Variable shadowing (NOT overriding)
    
    static void staticMethod() { System.out.println("Child Static"); }
    @Override void dynamicMethod() { System.out.println("Child Dynamic"); }
    
    // final void finalMethod() { System.out.println("Child Final"); } ❌
    // Cannot override finalMethod() - Compiler Error!
    // we made method final so that no one can override it anywhere
}


public class L17 {

    public static void main(String[] args) {

        System.out.println("--- 1. RUN-TIME POLYMORPHISM (DYNAMIC BINDING) ---");
        /*
         * UNDER THE HOOD:
         * `Car myCar = new ElectricCar();`
         * 1. The Stack holds a reference of type `Car`.
         * 2. The Heap holds an actual object of type `ElectricCar`.
         * 3. When `myCar.accelerate()` is called, the JVM completely ignores the 
         * Stack type. It travels to the HEAP, looks inside the ElectricCar object, 
         * and executes its specific overridden method. This decision happens 
         * dynamically at Run-Time.
         */
        Car myCar = new ElectricCar();
        myCar.start();     // Calls Parent's concrete method
        myCar.accelerate(); // Calls Child's overridden method dynamically

        // The exact same reference type, reacting totally differently:
        myCar = new FuelCar();
        myCar.accelerate();

        // Animal example of run time polymorphism object creation:
        Animal c = new Cat();
        c.sound();
        Animal d = new Dog();
        d.sound();


        System.out.println("\n--- 2. INTERFACE CONTRACTS ---");
        FlyingCar fCar = new FlyingCar();
        fCar.accelerate();
        fCar.fly();


        System.out.println("\n--- 3. THE POLYMORPHISM 'GOTCHAS' (RULES) ---");
        
        Parent obj = new Child(); // Stack = Parent, Heap = Child

        /*
         * ⭐️⭐️RULE 1: VARIABLES DO NOT PARTICIPATE IN POLYMORPHISM.
         * The JVM resolves variables based on the STACK REFERENCE TYPE at 
         * Compile-Time, NOT the Heap Object at Run-Time.
         * Since `obj` is of type `Parent`, it prints Parent's 'x'.
         */
        System.out.println("Variable 'x': " + obj.x); // Prints 10, NOT 20!

        /*
         * ⭐️⭐️RULE 2: STATIC METHODS DO NOT PARTICIPATE IN POLYMORPHISM.
         * Static methods belong to the CLASS, not the object. The JVM checks 
         * the Stack reference type (`Parent`) and binds it at Compile-Time.
         * eg: A a = new B();  -> a.print();  -> print method A will be called.
         */
        System.out.print("Static Method: ");
        obj.staticMethod(); // Prints "Parent Static"

        /*
         * ⭐️⭐️RULE 3: ONLY INSTANCE METHODS BIND DYNAMICALLY.
         * Means: normal instance methods participate in runtime polymorphism.
         * i.e ✨Only non-static, non-final, non-private instance methods participate in runtime polymorphism (method overriding).
         * Because this is a normal instance method, the JVM goes to the Heap 
         * to execute the specific Object's code.
         */
        System.out.print("Dynamic Method: ");
        obj.dynamicMethod(); // Prints "Child Dynamic"
        
        /*
         * ⭐️⭐️RULE 4: FINAL & PRIVATE METHODS.
         * - ✨`final` methods cannot be overridden. They lock the implementation.
         * - ✨`private` methods are invisible to the child, so they physically 
         * cannot be overridden.
         * - ✨`final class` means the entire class is locked and cannot be extended.
         * i.e You cannot create child of that class
         */
    }
}


// 🔥Interface Complete Overview (Revision at once):

/* 
// Interface 1
interface Flyable {
    void fly();
}

// Interface 2
interface Swimmable {
    void swim();
}

// Abstract Class
abstract class Animal {
    abstract void eat();
    
    void sleep() {
        System.out.println("Animal sleeping");
    }
}

// Class implementing multiple interfaces + extending abstract class
class Duck extends Animal implements Flyable, Swimmable {
    
    @Override
    void eat() {
        System.out.println("Duck eating grains");
    }
    
    @Override
    public void fly() {
        System.out.println("Duck flying south");
    }
    
    @Override
    public void swim() {
        System.out.println("Duck swimming in pond");
    }
}

public class Main {
    public static void main(String[] args) {
        Duck d = new Duck();
        d.eat();    // From Animal
        d.sleep();  // From Animal
        d.fly();    // From Flyable
        d.swim();   // From Swimmable
        
        // Polymorphism
        Flyable f = new Duck();
        f.fly();  // Works!
        
        // f.swim();  // ❌ ERROR! f only knows about Flyable
    }
}


📝 SUMMARY (Key Takeaways)
1. Interface = Contract - Defines WHAT, not HOW
2. All methods are public abstract - No implementation
3. All variables are public static final - Constants only
4. Multiple implementation allowed - Solves diamond problem
5. Naming convention - Usually ends with "-able"
6. Represents capabilities - Not family relationships
7. Enables polymorphism - Same command, different responses
8. Cannot create objects - Only classes can be instantiated

👀Variables = Shared Constants
✨Why static final?
✓ No objects → Must belong to interface (static)
✓ Consistency → All implementations see same value (final)
✓ Thread safety → No synchronization needed
✓ Contract stability → Terms don't change

👀Methods (Pre-Java 8) = Object Contracts
✨Why no static?
✓ Polymorphism needs instance methods
✓ Interface defines WHAT, class implements HOW
✓ Static methods break runtime binding
✓ Contracts are for objects, not classes

👀Methods (Java 8+) = Mixed Purpose
✨Why allow static/default now?
✓ Provide utility methods (static)
✓ Provide backward compatibility (default)
✓ Keep abstract methods for core contracts

👀Modern Code Example (Java 8+):

interface PaymentProcessor {
    // ABSTRACT METHOD - Core contract (must implement)
    void processPayment(double amount);
    
    // STATIC METHOD (WITH body) - Utility helper
    static boolean isValidAmount(double amount) {
        return amount > 0;
    }
    
    // DEFAULT METHOD (WITH body) - Optional override
    default void printReceipt(double amount) {
        System.out.println("Receipt: $" + amount);
    }
}

class Stripe implements PaymentProcessor {
    public void processPayment(double amount) {         // must define abstract one but now not necessary for static and default
        if (PaymentProcessor.isValidAmount(amount)) {  // Call static
            System.out.println("Processing $" + amount);
            printReceipt(amount);  // Uses default
        }
    }
}

# 📊 Java Interface Comparison (Pre-Java 8 vs Java 8+)

| Feature            | Pre-Java 8                          | Java 8+                                  |
|-------------------|-------------------------------------|-------------------------------------------|
| Abstract methods  | ✅ Yes                               | ✅ Yes                                     |
| Static methods    | ❌ No                                | ✅ Yes (with body)                         |
| Default methods   | ❌ No                                | ✅ Yes (with body)                         |
| Variables         | public static final (by default)     | public static final (by default)           |
| Private methods   | ❌ No                                | ✅ Yes (Java 9+)                           |


⭐️⭐️Concept: Polymorphism in Interface

interface Flyable {
    void fly();  // This is a CONTRACT
}

class Bird implements Flyable {
    // Bird SIGNING the contract
    public void fly() {
        System.out.println("Bird flapping wings");
    }
}

// Using the contract
Flyable f = new Bird(); ✨
f.fly();  // ✨ Works because Bird signed the contract 

*/
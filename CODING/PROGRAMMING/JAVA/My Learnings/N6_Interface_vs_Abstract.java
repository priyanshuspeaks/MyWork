/* ============================================================================
 * MASTER GUIDE: ABSTRACT CLASS vs INTERFACE (SIMPLIFIED)
 * ============================================================================
 * 
 * 🎯 ABSTRACT CLASS = "IS-A" Relationship (Family)
 *    Use when: Related classes sharing common state + behavior
 *    
 * 🎯 INTERFACE = "CAN-DO" Capability (Skill)
 *    Use when: Unrelated classes need same capability OR multiple features needed
 * ============================================================================
 */

// ============================================================================
// 1. VEHICLE FAMILY → USE ABSTRACT CLASS ✅
// ============================================================================
/* WHY: All vehicles ARE related, share state (speed, color), share code (start, stop) */
abstract class Vehicle {
    protected String color;
    protected int speed;
    
    void start() { System.out.println("Vehicle starting..."); }
    void stop() { System.out.println("Vehicle stopping..."); }
    abstract void fuelUp();  // Each vehicle does it differently
}

class Car extends Vehicle {
    void fuelUp() { System.out.println("Car: Filling petrol"); }
}

class ElectricCar extends Vehicle {
    void fuelUp() { System.out.println("ElectricCar: Charging battery"); }
}


// ============================================================================
// 2. FLYING CAPABILITY → USE INTERFACE ✅
// ============================================================================
/* WHY: Bird, Airplane, Kite are NOT related, but all CAN fly */
interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() { System.out.println("Bird: Flapping wings"); }
}

class Airplane implements Flyable {
    public void fly() { System.out.println("Airplane: Using jet engines"); }
}

class Kite implements Flyable {
    public void fly() { System.out.println("Kite: Floating in wind"); }
}


// ============================================================================
// 3. MULTIPLE INHERITANCE → MUST USE INTERFACE ✅
// ============================================================================
/* WHY: Java doesn't allow extending multiple classes, but Duck needs Swim + Fly + Run */
interface Swimmable { void swim(); }
interface Runnable { void run(); }

class Duck implements Flyable, Swimmable, Runnable {
    public void fly() { System.out.println("Duck: Flying south"); }
    public void swim() { System.out.println("Duck: Swimming in pond"); }
    public void run() { System.out.println("Duck: Waddling on land"); }
}


// ============================================================================
// 4. SHARING CODE → USE ABSTRACT CLASS ✅
// ============================================================================
/* WHY: All games share SAME initialization code - avoid duplication */
abstract class Game {
    final void playGame() {
        initialize();
        loadAssets();
        startGame();
    }
    
    void initialize() { System.out.println("Initializing game engine..."); }
    void loadAssets() { System.out.println("Loading assets..."); }
    abstract void startGame();  // Each game is different
}

class ChessGame extends Game {
    void startGame() { System.out.println("Chess: Setting up board"); }
}

class FootballGame extends Game {
    void startGame() { System.out.println("Football: Kickoff!"); }
}


// ============================================================================
// 5. API CONTRACT → USE INTERFACE ✅
// ============================================================================
/* WHY: Define standard contract, different vendors implement differently */
interface PaymentProcessor {
    void processPayment(double amount);
    void refund(String id);
}

class PayPal implements PaymentProcessor {
    public void processPayment(double amount) { System.out.println("PayPal: Processing $"); }
    public void refund(String id) { System.out.println("PayPal: Refunding"); }
}

class Stripe implements PaymentProcessor {
    public void processPayment(double amount) { System.out.println("Stripe: Processing $"); }
    public void refund(String id) { System.out.println("Stripe: Refunding"); }
}


// ============================================================================
// 6. HYBRID APPROACH → BEST OF BOTH ✅
// ============================================================================
/* WHY: Abstract class for core family, Interfaces for extra capabilities */
interface Attackable { void attack(); }
interface Healable { void heal(); }

abstract class Character {
    protected int health;
    protected String name;
    void move() { System.out.println(name + " moving"); }
    abstract void specialAbility();
}

class Warrior extends Character implements Attackable {
    public void attack() { System.out.println("Warrior attacking"); }
    void specialAbility() { System.out.println("Berserker rage!"); }
}

class Priest extends Character implements Healable {
    public void heal() { System.out.println("Priest healing"); }
    void specialAbility() { System.out.println("Resurrection!"); }
}

class Paladin extends Character implements Attackable, Healable {
    public void attack() { System.out.println("Paladin striking"); }
    public void heal() { System.out.println("Paladin healing"); }
    void specialAbility() { System.out.println("Divine wrath!"); }
}


// ============================================================================
// QUICK TEST
// ============================================================================
public class N6_Interface_vs_Abstract {
    public static void main(String[] args) {
        System.out.println("=== 1. VEHICLE FAMILY (Abstract Class) ===");
        Vehicle car = new Car();
        car.start();
        car.fuelUp();
        
        System.out.println("\n=== 2. FLYING CAPABILITY (Interface) ===");
        Flyable bird = new Bird();
        bird.fly();
        
        System.out.println("\n=== 3. DUCK WITH MULTIPLE CAPABILITIES ===");
        Duck duck = new Duck();
        duck.fly();
        duck.swim();
        duck.run();
        
        System.out.println("\n=== 4. GAME TEMPLATE (Abstract Class) ===");
        Game chess = new ChessGame();
        chess.playGame();
        
        System.out.println("\n=== 5. RPG CHARACTERS (Hybrid) ===");
        Character warrior = new Warrior();
        warrior.name = "Warrior";
        ((Warrior) warrior).attack();
        warrior.specialAbility();
    }
}


/* ============================================================================
 * DECISION CHEAT SHEET (3 Questions)
 * ============================================================================
 * 
 * 1. Are classes closely related? (Family)
 *    YES → Abstract Class | NO → Interface
 * 
 * 2. Need to share state or code?
 *    YES → Abstract Class | NO → Interface
 * 
 * 3. Need multiple inheritance or adding capability?
 *    YES → Interface | NO → Abstract Class
 * 
 * REAL-WORLD ANALOGY:
 * - Abstract Class = Your DNA/Family (what you ARE)
 * - Interface = Your Skills (what you CAN DO)
 * 
 * EXAMPLES:
 * - Car IS-A Vehicle → Abstract Class
 * - Bird CAN-DO Fly → Interface
 * - Duck CAN-DO Fly + Swim → Multiple Interfaces
 * ============================================================================
 */

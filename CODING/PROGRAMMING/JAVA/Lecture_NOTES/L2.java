// ╔══════════════════════════════════════════════════════════════════╗
//  📘 Lecture 2: Write Your First JAVA Program | JVM, JDK & JRE Explained
// ╚══════════════════════════════════════════════════════════════════╝

// Topic:
// JVM vs JRE vs JDK,
// JSE vs JEE vs JME,
// Compilation & Interpretation,
// Writing the First Java Program.


// ===================================================================
// 1️⃣  THE JAVA HIERARCHY: JVM, JRE, and JDK
// ===================================================================

// To understand how Java works on your computer,
// you need to understand three nested components.
// Think of them as concentric circles.


// -------------------------------------------------------------------
// A. JVM (Java Virtual Machine) — The Inner Circle
// -------------------------------------------------------------------

// The JVM is a virtual computer inside your actual computer.

// Role:
// It takes the intermediate Bytecode (.class file)
// and translates it into the Machine Code (0s and 1s)
// that your specific processor understands.

// Additional Duties:
// 1. Security:
//    It provides the "Sandbox Model"
//    (a restricted, safe environment)
//    to prevent malicious code from harming your system.
//
// 2. Garbage Collection:
//    Automatically manages memory
//    by removing unused objects.


// -------------------------------------------------------------------
// B. JRE (Java Runtime Environment) — The Middle Circle
// -------------------------------------------------------------------

// The JVM alone cannot run a Java program because your code often
// needs to talk to the system
// (e.g., printing to the console, reading a file).

// Formula:
// JRE = JVM + Class Libraries

// Role:
// It provides the environment necessary to run a Java program.

// The Class Libraries are pre-written Java code (internal methods)
// that help your program perform standard tasks
// (like System.out.println).


// -------------------------------------------------------------------
// C. JDK (Java Development Kit) — The Outer Circle
// -------------------------------------------------------------------

// If you only have the JRE,
// you can run Java programs built by others,
// but you cannot write and compile your own.

// Formula:
// JDK = JRE + Development Tools (Compiler, Debugger, JavaDocs)

// Role:
// It provides everything you need to develop Java applications.

// The Compiler (javac) converts your raw .java Source Code
// into .class Bytecode.

// The Debugger helps you test your code line-by-line.


// Summary Visualization:
// [ JDK [ JRE [ JVM ] + Class Libraries ] + Compiler/Debugger ]


// ===================================================================
// 2️⃣  IS JAVA A COMPILED OR INTERPRETED LANGUAGE?
// ===================================================================

// Compiled Language (e.g., C++):
// A compiler reads the entire source code at once
// and translates it into machine code.
// Fast execution, but platform-dependent.

// Interpreted Language (e.g., Python):
// An interpreter translates the code line-by-line while running it.
// Slower execution, but often more flexible.

// Answer:
// Java is BOTH Compiled and Interpreted.


// -------------------------------------------------------------------
// How it works inside the JVM
// -------------------------------------------------------------------

// When Java was first created,
// the JVM used a pure Interpreter
// to translate Bytecode to Machine Code line-by-line.
// This allowed programs to start immediately,
// but made Java relatively slow.

// To fix this, modern JVMs use a hybrid approach:

// 1. Interpreter:
//    Translates less-frequent code line-by-line.
//
// 2. JIT (Just-In-Time) Compiler:
//    The JVM analyzes the Bytecode
//    and identifies "hotspots" (frequently used code).
//    The JIT compiler instantly compiles these hotspots
//    into Machine Code all at once,
//    drastically speeding up execution.


// ===================================================================
// 3️⃣  DIFFERENT EDITIONS OF JAVA
// ===================================================================

// Over time, Java evolved to serve different purposes.
// There are three main editions:

// 1. JSE (Java Standard Edition):
//    Also known as "Core Java".
//    This is what you learn first.
//    It includes OOP concepts, basic classes,
//    and everything needed to write standard applications.

// 2. JEE (Java Enterprise Edition):
//    Also known as Jakarta EE.
//    Built on top of JSE.
//    Used for building large-scale,
//    enterprise-level web applications and websites
//    (used heavily alongside frameworks like Spring Boot).

// 3. JME (Java Micro Edition):
//    A lightweight version used in the past
//    for old mobile phones and embedded systems.
//    Note: This is mostly obsolete now
//    as Android (using standard Java/Kotlin) has replaced it.


// ===================================================================
// 4️⃣  WRITING AND RUNNING YOUR FIRST JAVA PROGRAM
// ===================================================================

// Step 1: Write the Code
// Create a file named Demo.java
// in your IDE (like VS Code) or a text editor.

public class L2 {

    public static void main(String[] args) {

        // This line prints text to the console
        System.out.println("Hello World");

    }
}
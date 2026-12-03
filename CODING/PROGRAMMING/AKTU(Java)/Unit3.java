/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT III SUPPLEMENT (THE MISSING NEW FEATURES)
 * =======================================================================================================
 * TOPICS COVERED: Base64 Encode/Decode, Try-with-resources, Type Annotations, Repeating Annotations, 
 * Java Module System, Diamond Syntax, and the forEach() method.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: DATA SECURITY & RESOURCE MANAGEMENT (JAVA 7/8/9)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: Base64 Encode and Decode (Java 8)]
 * Before Java 8, developers had to rely on third-party libraries (like Apache Commons) to encode data 
 * for safe transmission over networks (URLs, HTTP headers). Java 8 introduced the `java.util.Base64` class.
 * - Encoding: Translates binary data (or strings) into a safe, printable ASCII format.
 * - Decoding: Reverts the Base64 ASCII string back to its original raw byte form.
 * - Types supported: Basic (Standard), URL (Safe for web links), and MIME (For emails).
 *
 * [EXAM 7-MARKER: Try-with-resources Statement]
 * Introduced in Java 7 and improved in Java 9. It is an exception-handling mechanism that automatically 
 * closes resources (like database connections, File I/O streams) when the `try` block finishes. 
 * - The Mechanism: Any object declared inside the parentheses of the `try(...)` block must implement the 
 * `java.lang.AutoCloseable` interface. 
 * - The Benefit: It completely eliminates the need for bulky `finally` blocks and prevents memory leaks 
 * caused by developers forgetting to write `.close()`.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: MODERN ANNOTATIONS (JAVA 8)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Type Annotations]: Before Java 8, annotations could only be applied to declarations 
 * (like class, method, or field definitions). Java 8 expanded this, allowing annotations to be placed 
 * ANYWHERE a type is used (e.g., `new @Interned MyObject()`, or `String @NonNull [] words`). This helps 
 * strict compiler checks prevent errors like NullPointerExceptions.
 *
 * [EXAM 7-MARKER: Repeating Annotations]
 * Prior to Java 8, you could not apply the exact same annotation to a class or method more than once.
 * If you wanted to schedule a method to run at two different times, it was illegal. Java 8 introduced 
 * Repeating Annotations, allowing the same annotation to be stacked.
 * - The Mechanic: It requires a "Container Annotation" to hold the array of repeated annotations, and 
 * the target annotation must be marked with `@Repeatable`.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: MODULARITY & SYNTAX ENHANCEMENTS (JAVA 9)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Java Module System (Project Jigsaw)]
 * The biggest change in Java 9. Before Java 9, applications were built as massive, monolithic `.jar` 
 * files, meaning even tiny apps had to load the entire massive Java standard library into memory.
 * - Modularity: It allows developers to bundle code into independent "Modules". A module is a group of 
 * closely related packages.
 * - `module-info.java`: The blueprint file for a module.
 * - `exports` keyword: Defines which packages this module allows the outside world to see (Strict Encapsulation).
 * - `requires` keyword: Defines which external modules this module depends on.
 * - Benefit: Drastically reduces JVM startup time and memory footprint, making Java viable for IoT devices.
 *
 * [EXAM 2-MARKER: Diamond Syntax with Anonymous Classes]: The Diamond operator `<>` was introduced in 
 * Java 7 to auto-infer generic types (e.g., `List<String> list = new ArrayList<>();`). However, Java 7 
 * banned using `<>` with Anonymous Inner Classes. Java 9 fixed this, allowing `<>` to be used seamlessly 
 * when instantiating generic anonymous classes.
 *
 * [EXAM 2-MARKER: `forEach` Method]: Added as a `default` method in the `Iterable` interface in Java 8. 
 * It iterates over a collection using the `Consumer` Functional Interface, allowing developers to write 
 * hyper-clean, one-line iteration loops using Lambdas.
 */

import java.lang.annotation.*;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

// ===============================================================================================
// EXAM CODE 1: REPEATING ANNOTATIONS ARCHITECTURE
// ===============================================================================================
// Step 1: Create the Container Annotation (To hold the array of schedules)
@Retention(RetentionPolicy.RUNTIME)
@interface Schedules {
    Schedule[] value();
}

// Step 2: Create the Actual Annotation and mark it as @Repeatable
@Repeatable(Schedules.class)
@Retention(RetentionPolicy.RUNTIME)
@interface Schedule {
    String day();
}

// Step 3: Apply the Repeating Annotation
class BackupTask {
    @Schedule(day = "Monday")
    @Schedule(day = "Friday") // Previously illegal, now allowed in Java 8!
    public static void runBackup() {
        System.out.println("Executing system backup...");
    }
}

public class Unit3 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING JAVA 8/9 NEW FEATURES ===");

        // ===============================================================================================
        // EXAM CODE 2: BASE64 ENCODE & DECODE
        // ===============================================================================================
        String originalText = "AKTU Exam Secrets 2026";
        
        // 1. Encoding (String to Bytes to Base64 String)
        String encodedText = Base64.getEncoder().encodeToString(originalText.getBytes());
        System.out.println("\nOriginal: " + originalText);
        System.out.println("Base64 Encoded: " + encodedText); // Outputs unreadable ASCII
        
        // 2. Decoding (Base64 String back to raw Bytes to String)
        byte[] decodedBytes = Base64.getDecoder().decode(encodedText);
        String decodedText = new String(decodedBytes);
        System.out.println("Base64 Decoded: " + decodedText);

        // ===============================================================================================
        // EXAM CODE 3: FOREACH METHOD & DIAMOND SYNTAX
        // ===============================================================================================
        // Diamond Syntax <> inferring Integer automatically
        List<Integer> codes = Arrays.asList(200, 404, 500);
        
        System.out.print("\nForEach Method Output: ");
        // Iterable.forEach() taking a Lambda Expression (Consumer)
        codes.forEach(code -> System.out.print(code + " "));
        System.out.println();
    }
}
/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT II/III - BATCH 7.5 (FILE I/O & SERIALIZATION SUPPLEMENT)
 * =======================================================================================================
 * TOPICS COVERED: Byte Streams vs Character Streams, FileInputStream/FileOutputStream (File Copying), 
 * Object Serialization, Deserialization, and the `transient` keyword.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: THE STREAM ARCHITECTURE (HIGHLY TESTED)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Differentiate between Byte Stream and Character Stream]
 * 1. Byte Stream: 
 *    - Processes data 8 bits (1 byte) at a time.
 *    - Used for reading/writing RAW BINARY DATA (e.g., images, audio files, PDFs, zip files).
 *    - Base abstract classes: `InputStream` and `OutputStream`.
 *    - Concrete implementations: `FileInputStream`, `FileOutputStream`.
 * 
 * 2. Character Stream:
 *    - Processes data 16 bits (2 bytes - Unicode) at a time.
 *    - Used strictly for reading/writing PLAIN TEXT FILES (e.g., .txt, .csv, .java files).
 *    - Automatically handles character encoding for different global languages.
 *    - Base abstract classes: `Reader` and `Writer`.
 *    - Concrete implementations: `FileReader`, `FileWriter`.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: SERIALIZATION & SECURITY
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Explain Object Serialization and Deserialization]
 * - Serialization: The process of converting the state of a live Java object (from RAM) into a static 
 *   Byte Stream. This allows the object to be saved to a hard drive or sent over a network. 
 *   Achieved using `ObjectOutputStream`.
 * - Deserialization: The reverse process. Reconstructing the Byte Stream back into a live Java object 
 *   in memory. Achieved using `ObjectInputStream`.
 * 
 * [EXAM 2-MARKER: The `Serializable` Interface]: To serialize an object, its class MUST implement 
 * `java.io.Serializable`. This is a "Marker Interface" (it has no methods). It acts as a security 
 * flag, telling the JVM: "I give you permission to convert my data into raw bytes."
 * 
 * [EXAM 2-MARKER: Role of the `transient` keyword]: A security modifier used during serialization. 
 * If a variable (like a password or PIN) is marked `transient`, the JVM will completely IGNORE it 
 * during serialization. When deserialized, that variable will just return its default value (null or 0).
 */

import java.io.*;

// ===============================================================================================
// EXAM CODE 1: THE SERIALIZATION BLUEPRINT
// ===============================================================================================
// Must implement the marker interface, otherwise JVM throws NotSerializableException
class UserAccount implements Serializable {
    String username;
    
    // The transient keyword prevents this sensitive data from being saved to the hard drive
    transient String password; 

    UserAccount(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

// AktuUnitTwoFileIO
public class B7Supplement {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING FILE I/O & SERIALIZATION ===");

        // ===============================================================================================
        // EXAM CODE 2: FILE COPY USING BYTE STREAMS (CLASSIC SECTION C 10-MARKER)
        // ===============================================================================================
        // Using "Try-with-Resources" syntax to automatically close streams and prevent memory leaks.
        // If asked in exam, you can write this exact block.
        try (FileInputStream in = new FileInputStream("source.txt");
             FileOutputStream out = new FileOutputStream("destination.txt")) {
            
            int byteData;
            // Read 1 byte at a time. read() returns -1 when the End Of File (EOF) is reached.
            while ((byteData = in.read()) != -1) {
                out.write(byteData); // Write the exact byte to the new file
            }
            System.out.println("1. File copied successfully using Byte Streams.");
            
        } catch (FileNotFoundException e) {
            System.out.println("File not found! Create 'source.txt' first.");
        } catch (IOException e) {
            System.out.println("I/O Error occurred.");
        }

        // ===============================================================================================
        // EXAM CODE 3: SERIALIZATION & DESERIALIZATION EXECUTION
        // ===============================================================================================
        UserAccount myUser = new UserAccount("admin_aktu", "superSecret123!");
        String filename = "userData.ser";

        // PHASE 1: SERIALIZATION (Saving Object to File)
        try (FileOutputStream fileOut = new FileOutputStream(filename);
             ObjectOutputStream objOut = new ObjectOutputStream(fileOut)) {
            
            objOut.writeObject(myUser);
            System.out.println("2. Object Serialized and saved to " + filename);
            
        } catch (IOException e) {
            e.printStackTrace();
        }

        // PHASE 2: DESERIALIZATION (Reading Object back to RAM)
        try (FileInputStream fileIn = new FileInputStream(filename);
             ObjectInputStream objIn = new ObjectInputStream(fileIn)) {
            
            // We must explicitly downcast the returned Object back to UserAccount
            UserAccount loadedUser = (UserAccount) objIn.readObject();
            
            System.out.println("3. Object Deserialized successfully.");
            System.out.println("   Username: " + loadedUser.username);
            
            // PROOF OF TRANSIENT KEYWORD: Password will be NULL!
            System.out.println("   Password: " + loadedUser.password); 
            
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
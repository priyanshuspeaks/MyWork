# ==============================================================================
# MASTER SNIPPET: AKTU PYTHON UNIT 4 (STRICT SYLLABUS MATCH)
# TOPICS: Reading files, Writing files, read(), readline(), readlines(), 
#         write(), writelines(), Manipulating file pointers (seek).
# ==============================================================================

"""
FIRST PRINCIPLES & DEEP MECHANICS:
When Python opens a file, it does not instantly load the whole file into RAM (which 
would crash your PC for a 50GB file). Instead, the OS creates a "File Object" 
(a buffer stream) and places a Byte-Offset Pointer (a cursor) at byte index 0.

MODES (Crucial for Exams):
- 'r' : Read-only (Default). Throws error if file doesn't exist.
- 'w' : Write-only. Overwrites existing file completely. Creates new if missing.
- 'a' : Append. Writes data to the end of the file. Creates new if missing.
- 'r+': Read and Write. Pointer placed at the beginning.
"""

# ------------------------------------------------------------------------------
# 1. UNDERSTANDING WRITE FUNCTIONS: write() vs writelines()
# ------------------------------------------------------------------------------
def aktu_writing_mechanics():
    # Using the 'with' statement (Context Manager) automatically handles memory 
    # cleanup and calls f.close() even if the program crashes inside the block.
    with open("aktu_exam.txt", "w") as f:
        
        # METHOD 1: write()
        # Takes a single string and flushes it to the file buffer.
        f.write("Line 1: Python is dynamically typed.\n")
        
        # METHOD 2: writelines()
        # Takes an ITERABLE (like a list or tuple) of strings.
        # CPU Note: Faster than a 'for' loop using write() because it minimizes 
        # I/O overhead with the Operating System.
        # Rule: It DOES NOT automatically add '\n' (newlines). You must provide them.
        list_of_strings = ["Line 2: Unit 4 is File I/O.\n", "Line 3: Master the basics.\n"]
        f.writelines(list_of_strings)


# ------------------------------------------------------------------------------
# 2. UNDERSTANDING READ FUNCTIONS: read(), readline(), readlines()
# ------------------------------------------------------------------------------
def aktu_reading_mechanics():
    with open("aktu_exam.txt", "r") as f:
        
        # METHOD 1: read(size)
        # Reads 'size' bytes. If left empty, it reads the ENTIRE remaining file 
        # into RAM as a SINGLE giant string.
        first_chunk = f.read(7)
        print(f"read(7) Output: '{first_chunk}'") # Output: 'Line 1:'
        
        # METHOD 2: readline()
        # Reads until it hits a newline character ('\n').
        # Returns a SINGLE string. Memory-efficient for massive files.
        remainder_of_line = f.readline() 
        print(f"readline() Output: '{remainder_of_line.strip()}'") 
        
        # METHOD 3: readlines()
        # Reads the entire remaining file and returns a LIST where each element 
        # is a string representing one line.
        remaining_lines = f.readlines()
        print(f"readlines() Output (Type: {type(remaining_lines)}): {remaining_lines}")


# ------------------------------------------------------------------------------
# 3. MANIPULATING FILE POINTERS: seek() and tell()
# ------------------------------------------------------------------------------
"""
MENTAL MODEL (File stored in RAM):
Index:     0  1  2  3  4  5  6  7  8  9
Bytes:     [A][K][T][U][ ][E][X][A][M][S]
Pointer:   ^ (f.seek(0))
Pointer:               ^ (f.seek(5)) -> Next read() starts at 'E'

f.seek(offset, whence)
- offset: Number of bytes to move.
- whence: 0 (Absolute start), 1 (Relative to current position), 2 (Relative to end).
          Note: In text mode ('r'), whence can only be 0 safely.
"""
def file_pointer_manipulation():
    with open("aktu_exam.txt", "r") as f:
        # tell() returns the current integer byte position of the cursor
        print(f"\nPointer at start: {f.tell()}") 
        
        f.read(10) # Move cursor forward by 10 bytes
        print(f"Pointer after read(10): {f.tell()}")
        
        # seek() overrides the cursor, jumping directly to a specific byte in memory.
        # This is O(1) time complexity access.
        f.seek(14) 
        print(f"Pointer after seek(14): {f.tell()}")
        print(f"Reading from byte 14: '{f.read(6)}'")


if __name__ == "__main__":
    aktu_writing_mechanics()
    aktu_reading_mechanics()
    file_pointer_manipulation()
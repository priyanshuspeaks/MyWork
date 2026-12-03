/*
================================================================================
C++ vs JAVA: 2-D ARRAYS INTERNAL ARCHITECTURE
================================================================================

## C++: True 2-D Array (Contiguous Memory)

int arr[2][3] = {{1,2,3}, {4,5,6}};

MEMORY LAYOUT:
[1][2][3][4][5][6]  ← Single contiguous block
└─row0─┘└─row1─┘

- All elements stored CONTINUOUSLY in one chunk
- Compiler needs COLUMN SIZE to calculate: address = base + (row * cols + col) * sizeof(int)
- FIXED rectangular shape — can't make jagged arrays


## Java: Array of Arrays (Object References)

int[][] arr = new int[2][3];

MEMORY LAYOUT:
arr (reference) → [row0_ref][row1_ref]  ← Array of references
                      ↓        ↓
                   [1][2][3]  [4][5][6]  ← Separate array objects

- 'arr' is an ARRAY OF REFERENCES (pointers)
- Each row is a SEPARATE ARRAY OBJECT in heap
- Rows can point to arrays of DIFFERENT SIZES (jagged arrays)


## WHY THE DIFFERENT RULES?

| Aspect              | C++                     | Java                          |
|---------------------|-------------------------|-------------------------------|
| Memory              | Single contiguous block | Scattered objects in heap     |
| Calculation         | Direct offset math      | Two-step: arr[row] then [col] |
| Flexibility         | Fixed rectangle only    | Jagged arrays possible        |
| What compiler needs | Column size for offset  | Row size for reference array  |


## VISUAL COMPARISON

C++:                    Java:
┌─────────────┐        ┌─────────┐
│ 1  2  3  4  │        │ ref │ ref │ ─┐
│ 5  6  7  8  │        └─────────┘    │
└─────────────┘            ↓           │
(one block)            ┌───────┐       │
                       │1 2 3 4│       │
                       └───────┘       │
                           ↓           │
                       ┌───────┐◄──────┘
                       │5 6 7 8│
                       └───────┘


## DECLARATION RULES

C++:
- Column size is MANDATORY (needed for offset calculation)
- Row size is OPTIONAL (can be inferred from initialization)

int a[2][3] = {{1,2,3}, {4,5,6}};   // ✅ Both specified
int b[][3]  = {{1,2,3}, {4,5,6}};   // ✅ Row inferred as 2
int c[2][]  = {{1,2,3}, {4,5,6}};   // ❌ ERROR: column missing

JAVA:
- Row size is MANDATORY (needed for reference array)
- Column size is OPTIONAL (each row created separately)

int[][] a = new int[2][3];    // ✅ 2 rows, 3 columns
int[][] b = new int[2][];     // ✅ 2 rows, columns unspecified (jagged)
int[][] c = new int[][3];     // ❌ ERROR! Row size is mandatory


## JAGGED ARRAY EXAMPLE (Java only)

int[][] arr = new int[3][];  // 3 rows, columns not yet defined

arr[0] = new int[2];  // row 0 has 2 columns
arr[1] = new int[5];  // row 1 has 5 columns
arr[2] = new int[3];  // row 2 has 3 columns


SUMMARY:
- C++ uses flat contiguous memory (needs column size for math)
- Java uses references to separate arrays (needs row size for reference array)
================================================================================
*/
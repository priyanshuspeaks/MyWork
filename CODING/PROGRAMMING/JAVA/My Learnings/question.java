/* 
 * STUDENT GRADE MANAGEMENT SYSTEM
 * 
 * TASKS TO IMPLEMENT:
 * 
 * 1. DATA STORAGE:
 *    - Create a 2D jagged array to store grades for multiple students
 *    - Each student has different number of subjects (3-5 subjects)
 *    - Use byte for subject count, float for grades
 * 
 * 2. INPUT SECTION:
 *    - Use Scanner to input: student name, roll number (int), and grades
 *    - Validate: grades must be between 0.0 and 100.0
 *    - Use do-while to ensure at least one student is entered
 * 
 * 3. PROCESSING FUNCTIONS (Method Overloading):
 *    - calculateAverage(float[] grades) → returns float
 *    - calculateAverage(int[] marks) → returns double (overloaded)
 *    - calculateGrade(float average) → returns char (A-F using switch)
 *    - findHighestGrade(float[][] allGrades) → returns float
 * 
 * 4. RECURSIVE FEATURE:
 *    - Implement recursive method: sumOfGrades(float[] grades, int index)
 *    - Use it to verify your average calculation
 * 
 * 5. BITWISE BONUS (Optional but recommended):
 *    - Create a method using bitwise ops to check if roll number is even/odd
 * 
 * 6. OUTPUT SECTION:
 *    - Display: Name, Roll No, All Grades, Average, Grade, Status (Pass/Fail)
 *    - Use formatted printf for decimal precision (2 places)
 *    - Use nested loops to traverse the jagged array
 *    - Highlight students with average > 90 using a condition
 * 
 * 7. CONTROL FLOW CHALLENGES:
 *    - Use continue to skip invalid grade entries
 *    - Use labeled break to exit early if all students have perfect scores
 *    - Implement menu system using switch (1=Add, 2=Display, 3=Exit)
 * 
 * 8. TYPE CASTING DEMONSTRATION:
 *    - Explicitly cast float average to int for percentage display
 *    - Show type promotion when calculating class average
 */
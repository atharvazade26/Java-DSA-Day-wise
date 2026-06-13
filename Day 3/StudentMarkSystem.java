public class StudentMarkSystem {
    public static void main(String[] args) {
 
        String[] students = {
            "Amit", "Priya", "Rahul", "Sneha", "Raj",
            "Pooja", "Vikas", "Neha", "Arjun", "Divya"
        };
 
        int[] marks = {45, 78, 62, 89, 34,
                       91, 55, 73, 88, 67};
 
        // Print all students
        System.out.println("=== STUDENT MARK SYSTEM ===");
        System.out.println("---------------------------");
        for(int i = 0; i < students.length; i++) {
            System.out.println((i+1) + ". " +
                              students[i] + " = " + marks[i]);
        }
 
        // LINEAR SEARCH - Student name dhundho
        System.out.println("\n=== LINEAR SEARCH ===");
        searchStudent(students, "Arjun");
        searchStudent(students, "Rohit");
        searchStudent(students, "Divya");
    }
 
    // LINEAR SEARCH METHOD
    static void searchStudent(String[] students,
                              String name) {
        boolean found = false;
        int steps = 0;
 
        for(int i = 0; i < students.length; i++) {
            steps++;
            System.out.println("Checking: " + students[i]);
 
            if(students[i].equals(name)) {
                System.out.println("✅ Found: " + name +
                                 " at index " + i +
                                 " | Steps = " + steps);
                found = true;
                break;
            }
        }
 
        if(!found) {
            System.out.println("❌ " + name +
                             " Not Found!" +
                             " | Steps = " + steps);
        }
    }
}
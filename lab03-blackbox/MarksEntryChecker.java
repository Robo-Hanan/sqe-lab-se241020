import java.util.Scanner;

public class MarksEntryChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter marks (0 to 100): ");
        
        if (input.hasNextInt()) {
            int marks = input.nextInt();
            
            // The logic below determines if the marks are valid
            if (marks >= 0 && marks < 100) { 
                System.out.println("Valid marks entered.");
            } else if (marks < 0) {
                System.out.println("Invalid marks: Cannot be less than 0.");
            } else {
                System.out.println("Invalid marks: Cannot be greater than 100.");
            }
        } else {
            System.out.println("Invalid input: Please enter a whole number.");
        }
        input.close();
    }
}
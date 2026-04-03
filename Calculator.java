import java.util.Scanner;

public class Calculator {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=============================");
        System.out.println("   Simple Java Calculator    ");
        System.out.println("=============================");
        
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();
        
        System.out.println("-----------------------------");
        System.out.println("Choose Operation:");
        System.out.println("1. Addition       (+)");
        System.out.println("2. Subtraction    (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division       (/)");
        System.out.println("-----------------------------");
        System.out.print("Enter your choice (1-4): ");
        int choice = sc.nextInt();
        
        double result = 0;
        String operation = "";
        
        switch(choice) {
            case 1:
                result = num1 + num2;
                operation = "Addition";
                break;
            case 2:
                result = num1 - num2;
                operation = "Subtraction";
                break;
            case 3:
                result = num1 * num2;
                operation = "Multiplication";
                break;
            case 4:
                if(num2 == 0) {
                    System.out.println("❌ Error: Cannot divide by zero!");
                    return;
                }
                result = num1 / num2;
                operation = "Division";
                break;
            default:
                System.out.println("❌ Invalid choice!");
                return;
        }
        
        System.out.println("=============================");
        System.out.println("Operation : " + operation);
        System.out.println("Result    : " + num1 + 
                          " " + getSymbol(choice) + 
                          " " + num2 + " = " + result);
        System.out.println("=============================");
        
        sc.close();
    }
    
    // Helper method to get symbol
    public static String getSymbol(int choice) {
        switch(choice) {
            case 1: return "+";
            case 2: return "-";
            case 3: return "*";
            case 4: return "/";
            default: return "?";
        }
    }
}
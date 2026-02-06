import java.util.Scanner;

public class CalApp {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        //variable declarations
        int operator;
        double num1, num2, result ;

        // Loop to allow multiple calculations
        char again = 'y';
        while (again=='y') {
            
        
        // Displaying the calculator menu
        System.out.println("###########################################");
        System.out.println("###########################################");
        System.out.println("### CALCULATOR PROGRAM FOR TWO NUMBERS  ###");
        System.out.println("###########################################");
        System.out.println("###########################################");
        System.out.println("###   Available operations              ###");
        System.out.println("###   1. Addition (+)                   ###");
        System.out.println("###   2. Subtraction (-)                ###");  
        System.out.println("###   3. Multiplication (*)             ###");  
        System.out.println("###   4. Division (/)                   ###");
        System.out.println("###   5. Mod (%)                        ###");
        System.out.println("###########################################");
        System.out.println("Enter preferred operation symbol(e.g. 1): ");
        operator = scanner.nextInt();

        System.out.println("Enter first number: ");
        num1 = scanner.nextDouble();

        System.out.println("Enter second number: ");
        num2 = scanner.nextDouble();

        // Performing the selected operation

        switch (operator){
            case 1:
                result = num1 + num2;
                System.out.println("The addition of " + num1 + " and " + num2 + " is: " + result);
            break;

            case 2:
            result = num1 - num2;
            System.out.println("The subtraction of " + num1 + " and " + num2 + " is: " + result);
            break;

            case 3:
            result = num1 * num2;
            System.out.println("The multiplication of " + num1 + " and " + num2 + " is: " + result);
            break;

            case 4:
            result= num1 / num2;
            System.out.println("The division of " + num1 + " and " + num2 + " is: " + result);  
            break;

            case 5:
            result = num1 % num2;
            System.out.println("The modulus of " + num1 + " and " + num2 + " is: " + result);
            break;
            default:
                System.out.println("Invalid operation symbol!");
                break;
        }
        System.out.println("Would you like to perform another operation? (y/n)");
        again = scanner.next().charAt(0);
    
        scanner.close();
    }
    }
}
 
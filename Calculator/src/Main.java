import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = input.nextDouble();
        System.out.print("Enter second number: ");
        double b = input.nextDouble();
        System.out.print("Choose: add, sub, mul, or div: ");
        String choice = input.next();
        if (choice.equals("add")) {
            Addition op = new Addition();
            System.out.println("Result: " + op.calculate(a, b));
        }
        else if (choice.equals("sub")) {
            Subtraction op = new Subtraction();
            System.out.println("Result: " + op.calculate(a, b));
        }
        else if (choice.equals("mul")) {
            Multiplication op = new Multiplication();
            System.out.println("Result: " + op.calculate(a, b));
        }
        else if (choice.equals("div")) {
            Division op = new Division();
            System.out.println("Result: " + op.calculate(a, b));
        }
        else {
            System.out.println("Invalid choice!");
        }
        input.close();
    }
}
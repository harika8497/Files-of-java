class Calculator {
    double num1, num2;

    // Parameterized constructor
    public Calculator(double n1, double n2) {
        this.num1 = n1;
        this.num2 = n2;
    }

    // Basic arithmetic operations
    public double add() {
        return num1 + num2;
    }

    public double sub() {
        return num1 - num2;
    }

    public double mul() {
        return num1 * num2;
    }

    public double div() {
        if (num2 != 0)
            return num1 / num2;
        else {
            System.out.println("Division by zero not allowed!");
            return 0;
        }
    }

    // Method to display results
    public void displayResults() {
        System.out.println("Addition: " + add());
        System.out.println("Subtraction: " + sub());
        System.out.println("Multiplication: " + mul());
        System.out.println("Division: " + div());
    }
}

// Derived class demonstrating reusability and method overriding
class AdvancedCalculator extends Calculator {

    // Constructor
    public AdvancedCalculator(double n1, double n2) {
        super(n1, n2);
    }

    // Additional functionalities
    public double mod() {
        return num1 % num2;
    }

    public double sqrtFirst() {
        return Math.sqrt(num1);
    }

    public double sqrtSecond() {
        return Math.sqrt(num2);
    }

    // Overridden method
    @Override
    public void displayResults() {
        super.displayResults(); // call base class version
        System.out.println("Modulus: " + mod());
        System.out.println("Square Root of " + num1 + ": " + sqrtFirst());
        System.out.println("Square Root of " + num2 + ": " + sqrtSecond());
    }
}

// Demonstration class
public class CalculatorDemo {
    public static void main(String[] args) {
        // Dynamic Method Dispatch
        Calculator calc;

        // Base class reference, derived class object
        calc = new AdvancedCalculator(81, 9);

        // Calls overridden method at runtime
        calc.displayResults();
    }
}
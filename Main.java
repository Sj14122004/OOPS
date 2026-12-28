import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

// ABSTRACTION: says what every operation must do, not how it does it
abstract class Operation {
    private final String symbol; // ENCAPSULATION: private, read only through the getter

    Operation(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public abstract double apply(double a, double b);
}

// INHERITANCE: each operation extends Operation and gives its own version of apply()
class Addition extends Operation {
    Addition() {
        super("+");
    }

    @Override
    public double apply(double a, double b) {
        return a + b;
    }
}

class Subtraction extends Operation {
    Subtraction() {
        super("-");
    }

    @Override
    public double apply(double a, double b) {
        return a - b;
    }
}

class Multiplication extends Operation {
    Multiplication() {
        super("*");
    }

    @Override
    public double apply(double a, double b) {
        return a * b;
    }
}

class Division extends Operation {
    Division() {
        super("/");
    }

    @Override
    public double apply(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}

class Calculator {
    private final Map<String, Operation> operations = new LinkedHashMap<>();

    public void addOperation(Operation operation) {
        operations.put(operation.getSymbol(), operation);
    }

    public double calculate(double a, String symbol, double b) {
        Operation operation = operations.get(symbol);
        if (operation == null) {
            throw new IllegalArgumentException("Unknown operator: " + symbol);
        }
        // POLYMORPHISM: same call, but the actual object decides which apply() runs
        return operation.apply(a, b);
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.addOperation(new Addition());
        calculator.addOperation(new Subtraction());
        calculator.addOperation(new Multiplication());
        calculator.addOperation(new Division());

        Scanner scanner = new Scanner(System.in);
        System.out.println("Type a calculation with spaces, like 10 + 5 (or q to quit)");

        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }

            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("q")) {
                break;
            }

            String[] parts = line.split("\\s+");
            if (parts.length != 3) {
                System.out.println("Use this format: number operator number");
                continue;
            }

            try {
                double a = Double.parseDouble(parts[0]);
                double b = Double.parseDouble(parts[2]);
                System.out.println("= " + calculator.calculate(a, parts[1], b));
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter valid numbers");
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
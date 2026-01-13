import java.util.*;
//abstract class for elementary operations,modulo,log,ln,powers and trigonometric functions
abstract class ElementaryOperations {
    public abstract double calculate(double x, double y, String Operator);
    public abstract double calculateU(double value, String Operator);
}

//Interface factorial
interface AdvancedOperations {
    double factorial(int num);

}

//Inheritance of abstract class and interface
public class JavaScientificCalculator extends ElementaryOperations implements AdvancedOperations {


    @Override
    public double calculate(double x, double y, String operator) {
        switch (operator) {
            case "xʸ":
                return Math.pow(x, y);
            case "ʸ√x":
                if (y != 0) return Math.pow(x, 1.0 / y);
                else throw new ArithmeticException("Undefined");
            case "+":
                return x + y;
            case "-":
                return x - y;
            case "*":
                return x * y;
            case "÷":
                if (y != 0) return x / y;
                else throw new ArithmeticException("Undefined");
            case "%":
                if (y != 0) return x % y;
                else throw new ArithmeticException("Undefined");
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    @Override
    public double calculateU(double a, String operator) {
        switch (operator) {
            case "eˣ":
                return Math.exp(a);

            case "10ˣ":
                return Math.pow(10, a);
            case "²√x":
                return Math.sqrt(a);
            case "³√x":
                return Math.cbrt(a);
            case "x²":
                return Math.pow(a, 2);
            case "x³":
                return Math.pow(a, 3);
            case "1/x":
                if (a != 0) return 1 / a;
                else throw new ArithmeticException("Undefined");
            case "ln":
                if (a <= 0) throw new ArithmeticException("Undefined");
                return Math.log(a);
            case "log10":
                if (a <= 0) throw new ArithmeticException("Undefined");
                return Math.log10(a);
            case "sin":
                return Math.sin(Math.toRadians(a));
            case "cos":
                return Math.cos(Math.toRadians(a));
            case "tan":
                if (Math.abs(a % 180) == 90) throw new ArithmeticException("Undefined");
                return Math.tan(Math.toRadians(a));
            case "sinh":
                return Math.sinh(a);
            case "cosh":
                return Math.cosh(a);
            case "tanh":
                return Math.tanh(a);
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    @Override
    public double factorial(int num) {
        if (num < 0) throw new ArithmeticException("Invalid factorial");
        if (num == 0) return 1;
        double factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }
        return factorial;
    }

    private boolean isNumber(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return str.equals("π") || str.equals("e"); // Recognize constants as numbers
        }
    }

    private int getPrecedence(String operator){
        switch (operator) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "÷":
            case "%":
                return 2;
            default:
                return 0;
        }
    }

    private List<String> infixToPostfix(String expression) {
        List<String> output = new ArrayList<>();
        Stack<String> stack = new Stack<>();
        // Use a regex to split the expression into tokens
        String[] tokens = expression.split("(?<=[()+\\-*÷%])|(?=[()+\\-*÷%])");

        for (String token : tokens) {
            token = token.trim();
            if (token.isEmpty()) continue;

            if (isNumber(token)) {
                output.add(token);
            } else if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    output.add(stack.pop());
                }
                stack.pop(); // Remove the "(" from the stack
            } else if (token.equals("eˣ")) {
                stack.push(token); // Treat "eˣ" as a single operator
            } else {
                while (!stack.isEmpty() && getPrecedence(stack.peek()) >= getPrecedence(token)) {
                    output.add(stack.pop());
                }
                stack.push(token);
            }
        }

        while (!stack.isEmpty()) {
            output.add(stack.pop());
        }

        // Debug: Print the postfix expression
        System.out.println("Postfix: " + output);

        return output;
    }


        private double evaluatePostfix(List<String> postfix) {
            Stack<Double> stack = new Stack<>();

            for (String token : postfix) {
                if (isNumber(token)) {
                    stack.push(Double.parseDouble(token));
                } else {
                    switch (token) {
                        case "eˣ":
                            double a = stack.pop();
                            System.out.println("Computing eˣ for value: " + a); // Debug
                            stack.push(Math.exp(a)); // Compute e^a
                            break;

                        case "10ˣ":
                        double b = stack.pop();
                        stack.push(calculateU(b,"10ˣ"));
                        break;
                    case "²√x":
                        double c = stack.pop();
                        stack.push(calculateU(c, "²√x" ));
                        break;
                    case "³√x":
                        double d = stack.pop();
                        stack.push(calculateU(d,"³√x"));
                        break;
                    case "x²":
                    case "x³":
                    case "1/x":
                    case "ln":
                    case "log10":
                    case "sin":
                    case "cos":
                    case "tan":
                    case "sinh":
                    case "cosh":
                    case "tanh":
                        double unaryValue = stack.pop();
                        stack.push(calculateU(unaryValue, token));
                        break;
                    case "x!":
                        double factorialValue = stack.pop();
                        if (factorialValue != (int) factorialValue) {
                            throw new ArithmeticException("Factorial is only defined for integers.");
                        }
                        stack.push((double) factorial((int) factorialValue));
                        break;
                    case "xʸ":
                    case "ʸ√x":
                    case "+":
                    case "-":
                    case "*":
                    case "÷":
                    case "%":
                        double y = stack.pop();
                        double x = stack.isEmpty() ? 0 : stack.pop();
                        stack.push(calculate(x, y, token));
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown operator: " + token);
                }
            }
        }

        return stack.pop();
    }

    public double evaluateExpression(String expression) throws Exception {
        try {

            expression = expression.replace("π", String.valueOf(Math.PI));
            // Replace standalone "e" with its value, but not when it's part of "eˣ"
            expression = expression.replaceAll("\\be\\b", String.valueOf(Math.E));

            // Debug: Print the modified expression
            System.out.println("Modified Expression: " + expression);
            // Convert infix to postfix
            List<String> postfix = infixToPostfix(expression);
            // Debug: Print the postfix expression
            System.out.println("Postfix: " + postfix);

            // Evaluate postfix expression
            return evaluatePostfix(postfix);
        } catch (ArithmeticException e) {
            throw new Exception("Math Error: " + e.getMessage());
        } catch (Exception e) {
            throw new Exception("Syntax Error: " + e.getMessage());
        }
    }}
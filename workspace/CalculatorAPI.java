public class CalculatorAPI {
public double add(double a, double b) {
return a + b;
}

public double subtract(double a, double b) {
return a - b;
}

public double multiply(double a, double b) {
return a * b;
}

public double divide(double a, double b) {
if (b == 0) {
return Double.NaN;
}
return a / b;
}
}

public static void main(String[] args) {
CalculatorAPI calculator = new CalculatorAPI();
System.out.println("Addition: "+calculator.add(10, 5));
System.out.println("Subtraction: "+calculator.subtract(10, 5));
System.out.println("Multiplication: "+calculator.multiply(10, 5));
System.out.println("Division: "+calculator.divide(10, 5));
System.out.println("Division by zero: "+calculator.divide(10, 0));
}
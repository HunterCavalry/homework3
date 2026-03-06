interface Operation {
    int execute(int a, int b);
}

class Addition implements Operation {
    public int execute(int a, int b) {
        return a + b;
    }
}

class Subtraction implements Operation {
    public int execute(int a, int b) {
        return a - b;
    }
}

class Calculator {
    private Operation operation;

    public void setOperation(Operation operation) {
        this.operation = operation;
    }

    public int calculate(int a, int b) {
        return operation.execute(a, b);
    }
}

public class StrategyExample {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.setOperation(new Addition());
        System.out.println(calc.calculate(5, 3));

        calc.setOperation(new Subtraction());
        System.out.println(calc.calculate(5, 3));
    }
}
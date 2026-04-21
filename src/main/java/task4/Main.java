package task4;

interface Operation {
    double calculate(double a, double b);
}

public class Main {
    public static void main(String[] args) {

        Operation add = (a, b) -> a + b;
        Operation sub = (a, b) -> a - b;
        Operation mul = (a, b) -> a * b;
        Operation div = (a, b) -> b != 0 ? a / b : 0;

        System.out.println("Додавання: " + add.calculate(10, 5));
        System.out.println("Віднімання: " + sub.calculate(10, 5));
        System.out.println("Множення: " + mul.calculate(10, 5));
        System.out.println("Ділення: " + div.calculate(10, 5));
    }
}

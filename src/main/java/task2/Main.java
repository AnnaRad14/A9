package task2;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            numbers.add(random.nextInt(10) + 1);
        }

        System.out.println("Список: " + numbers);

        int sum = numbers.stream()
                .map(x -> x * x)
                .reduce(0, Integer::sum);

        System.out.println("Сума квадратів: " + sum);
    }
}
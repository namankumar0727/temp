package L1Java8.Consumer;

import java.util.*;
import java.util.function.Consumer;

public class ConsumerSquare {

    public static void main(String[] args) {

        Consumer<Integer> consumer = c -> {
            System.out.println("The square of the number is :" + c * c);
        };

        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        consumer.accept(number);

        sc.close();

    }
}

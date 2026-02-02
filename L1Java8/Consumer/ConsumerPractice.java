package L1Java8.Consumer;

import java.util.function.Consumer;

public class ConsumerPractice {
    public static void main(String[] args) {
        Consumer<String> consumer = c -> {
            System.out.println(c);
        };
        consumer.accept("Hey! I am studying Consumers");
    }

}

package L1Java8.LambdaExp;

import java.util.*;

interface FindGreater {
    String found(int a, int b);
}

public class GreaterNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FindGreater find = (a, b) -> {
            if (a > b) {
                return "A is greater than B";
            } else if (a < b) {
                return "B is greater than A";
            } else {
                return "Both are equal";
            }
        };

        String result = find.found(4, 5);
        System.out.println(result);
        sc.close();

    }
}

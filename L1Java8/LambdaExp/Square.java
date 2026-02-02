package L1Java8.LambdaExp;

import java.util.*;

interface PrintSquare {
    int print(int number);
}

public class Square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PrintSquare square = (number) -> {
            return number * number;
        };

        int num = sc.nextInt();
        int result = square.print(num);
        System.out.println(result);
        sc.close();

    }
}

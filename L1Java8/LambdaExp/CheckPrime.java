package L1Java8.LambdaExp;

import java.util.*;

interface CheckPrimeNumber {
    String check(int number);
}

public class CheckPrime {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CheckPrimeNumber checkNumber = (number) -> {
            if (number < 2) {
                return "It is not a prime number";
            } else if (number == 2) {
                return "It is a prime number";
            } else {
                for (int i = 2; i < number; i++) {
                    if (number % i == 0) {
                        return "It is not a prime number";
                    }
                }
                return "It is a prime number";
            }
        };

        int number = sc.nextInt();

        System.out.println(checkNumber.check(number));

        sc.close();

    }
}

package L1Java8.LambdaExp;

import java.util.*;

interface Find {
    String foundfactorial(int number);
}

public class FindFactorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Find found = (number) -> {
            int ans = 1;
            if (number < 0) {
                return "Invalid Number";
            } else if (number == 0 || number == 1) {
                return "Factorial is : " + 1;
            } else {
                for (int i = 1; i <= number; i++) {
                    ans *= i;
                }
            }
            return "Factorial is: " + ans;
        };

        int number = sc.nextInt();

        System.out.println(found.foundfactorial(number));

        sc.close();
    }
}

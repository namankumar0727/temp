package L1Java8.LambdaExp;

interface PrintHello {
    void printhello();
}

public class Print {

    public static void main(String args[]) {

        // Write a program to print "I am learning lambda expressions"

        PrintHello p = () -> {
            System.out.println("I am leaning Lambda Expression");
        };

        p.printhello();

    }

}
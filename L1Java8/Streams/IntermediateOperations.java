package L1Java8.Streams;

import java.util.List;
import java.util.Arrays;
import java.util.stream.*;
import java.util.ArrayList;

public class IntermediateOperations {
    public static void main(String args[]) {

        // Filter

        // 1st Method
        List<String> list = Arrays.asList("Aman", "Satyam", "Saud");

        long res = list.stream().filter(x -> x.startsWith("A")).count();

        System.out.println(res);

        // 2nd Method
        list.stream().filter(x -> x.startsWith("A")).forEach(System.out::print);

        // Map

        list.stream().map(String::toUpperCase).forEach(System.out::print);

        // Sorting the stream

        list.stream().sorted().forEach(System.out::println);

        // Sorting the stream using a comparator

        list.stream().sorted((a, b) -> a.length() - b.length()).forEach(System.out::print);

        System.out.println(list);

        // Distinct

        List<String> NewList = Arrays.asList("AB", "AB", "EF");

        System.out.println(NewList.stream().filter(x -> x.startsWith("A")).distinct().count());

        // Limit
        System.out.println(Stream.iterate(1, x -> x + 1).limit(100).collect(Collectors.toList()));

        // Skip
        System.out.println(Stream.iterate(1, x -> x + 1).skip(10).limit(100).collect(Collectors.toList()));

    }

}

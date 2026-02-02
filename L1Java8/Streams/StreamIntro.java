package L1Java8.Streams;

import java.util.*;
import java.util.stream.*;

public class StreamIntro {
    public static void main(String[] args) {

        // Making a stream form the given list
        List<Integer> list = new ArrayList<>();
        Collections.addAll(list, 1, 2, 3, 4, 5);
        Stream<Integer> stream = list.stream();

        stream.forEach(System.out::print);

        // Using the Array List

        Integer[] array = { 12, 3, 4, 5, 6 };

        Stream<Integer> stream2 = Arrays.stream(array);

        stream2.forEach(System.out::println);

        // Using a Character arrays

        Character[] array2 = { 'a', 'b', 'c', 'd', 'e' };

        Stream<Character> stream3 = Arrays.stream(array2);

        stream3.forEach(System.out::print);

        // Using the string

        String str = "I am currently studying Streams";

        List<String> list2 = Arrays.asList(str.split(" "));

        list2.stream().sorted().forEach(System.out::println);

        // Infinite Stream

        Stream<Integer> stream5 = Stream.generate(() -> 1);

        stream5.forEach(System.out::print);

        // Infinte stream 2

        List<Integer> list5 = Stream.iterate(1, x -> x + 1).limit(100).collect(Collectors.toList());

        list5.forEach(System.out::println);

    }

}
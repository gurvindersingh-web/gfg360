package _dsa;

import java.util.*;
import java.util.stream.*;

class Array {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        List<Integer> result = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 5)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(result);

    }
}

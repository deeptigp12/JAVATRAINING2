package com;

import java.util.*;

public class ArrayListStreamDemo {
    public static void main(String[] args) {
        // Sample ArrayList
        List<Integer> numbers = Arrays.asList(10, 5, 20, 10, 30, 5, 40, 15, 50);

        System.out.println("Original List: " + numbers);

        // Using Stream operations
        numbers.stream()
               .filter(n -> n > 10)           // keep only numbers greater than 10
               .distinct()                   // remove duplicates
               .sorted(Comparator.reverseOrder())   // sort desc order
               .skip(1)                      // skip first element after sorting
               .limit(3)                     // take only 3 elements
               .forEach(System.out::println); // terminal op -> print each
    }
}

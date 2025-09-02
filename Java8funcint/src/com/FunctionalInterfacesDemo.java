package com;

import java.util.function.*;

public class FunctionalInterfacesDemo {
    public static void main(String[] args) {
        
        // 1️⃣ Predicate<T> -> checks condition (input -> boolean)
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Predicate Example:");
        System.out.println("10 is even? " + isEven.test(10));
        System.out.println("7 is even? " + isEven.test(7));
        System.out.println();

        // 2️⃣ Consumer<T> -> consumes input (input -> no return)
        Consumer<String> greet = name -> System.out.println("Hello, " + name + "!");
        System.out.println("Consumer Example:");
        greet.accept("Deepti");
        greet.accept("Gowtham");
        System.out.println();

        // 3️⃣ Supplier<T> -> supplies result (no input -> output)
        Supplier<Double> randomNum = () -> Math.random();
        System.out.println("Supplier Example:");
        System.out.println("Random Number: " + randomNum.get());
        System.out.println("Random Number: " + randomNum.get());
        System.out.println();

        // 4️⃣ Function<T, R> -> transforms data (input -> output)
        Function<String, Integer> strLength = str -> str.length();
        System.out.println("Function Example:");
        System.out.println("Length of 'Java' : " + strLength.apply("Java"));
        System.out.println("Length of 'FunctionalInterface' : " + strLength.apply("FunctionalInterface"));
    }
}

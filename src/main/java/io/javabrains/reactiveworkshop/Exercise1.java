package io.javabrains.reactiveworkshop;

import java.util.List;

import static io.javabrains.reactiveworkshop.StreamSources.intNumbersStream;
import static io.javabrains.reactiveworkshop.StreamSources.userStream;

public class Exercise1 {

    static void main() {

        // Use StreamSources.intNumbersStream() and StreamSources.userStream()

        // Print all numbers in the intNumbersStream stream
        List<Integer> result_1 = intNumbersStream().toList();
        check("Print all.",
                List.of(0, 2, 4, 6, 8, 10, 12, 14, 16, 18), result_1);

        // Print numbers from intNumbersStream that are less than 5
        List<Integer> result_2 = intNumbersStream()
                .filter(n -> n < 5)
                .toList();
        check("Print less than 5.", List.of(0, 2, 4), result_2);


        // Print the second and third numbers in intNumbersStream that's greater than 5
        List<Integer> result_3 = intNumbersStream()
                .filter(n -> n > 5)
                .skip(1)
                .limit(2)
                .toList();
        check("Print second and third > 5.",
                List.of(8, 10), result_3);

        //  Print the first number in intNumbersStream that's greater than 5.
        //  If nothing is found, print -1
        int result_4 = intNumbersStream()
                .filter(n -> n > 5)
                .findFirst()
                .orElse(-1);
        check("Print first > 5.", 6, result_4);

        // Print first names of all users in userStream
        List<String> result_5 = userStream()
                .map(u -> u.getFirstName())
                .toList();
        check("Print first names of all users.",
                List.of("Lionel", "Cristiano", "Diego", "Zinedine", "Jürgen", "Gareth"),
                result_5);

        // Print first names in userStream for users that have IDs from number stream
        List<String> result_6 = userStream()
                .filter(u -> intNumbersStream().anyMatch(n -> n == u.getId()))
                .map(user -> user.getFirstName())
                .toList();
        check("6.1 Print first names in userStream for users that have IDs from number stream.",
                List.of("Cristiano", "Diego", "Zinedine", "Gareth"),
                result_6);

        List<String> result_6_2 = intNumbersStream()
                .flatMap(id -> userStream().filter(u -> u.getId() == id))
                .map(user -> user.getFirstName())
                .toList();
        check("6.2 Print first names in userStream for users that have IDs from number stream.",
                List.of("Cristiano", "Diego", "Zinedine", "Gareth"),
                result_6_2);


    }

    private static void check(String name, Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError(name + ": expected " + expected + " but got " + actual);
        }
        System.out.println(name + " OK");
        System.out.println("Result: " + actual);
    }
}

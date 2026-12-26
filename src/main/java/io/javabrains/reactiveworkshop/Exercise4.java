package io.javabrains.reactiveworkshop;

import java.io.IOException;
import java.util.Optional;

public class Exercise4 {

    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumberMono()

        // Print the value from intNumberMono when it emits
        ReactiveSources.intNumberMono().subscribe(n -> System.out.println(n));

        // Get the value from the Mono into an integer variable
        Integer number = ReactiveSources.intNumberMono().block();
        if (number != null)
            System.out.println("Mono Number: " + number);
        else
            System.out.println("Mono is null");

        Optional<Integer> opNumber = ReactiveSources.intNumberMono().blockOptional();
        if (opNumber.isEmpty())
            System.out.println("OpNumber is empty");
        else
            System.out.println("Optional Mono Number: " + opNumber.get());

    }

}

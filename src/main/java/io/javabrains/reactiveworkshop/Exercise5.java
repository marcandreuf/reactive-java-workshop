package io.javabrains.reactiveworkshop;

import java.io.IOException;

public class Exercise5 {

    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumberFlux() and ReactiveSources.userMono()

        // Subscribe to a flux using the error and completion hooks
        ReactiveSources.intNumbersFlux().subscribe(
                event -> System.out.println("Success: " + event),
                err -> System.out.println("Error: " + err.getMessage()),
                () -> System.out.println("IntNumber subscribe is complete."));

        // Subscribe to a flux using an implementation of BaseSubscriber
        ReactiveSources.userMono().subscribe(
                e -> System.out.println(e),
                err -> System.out.println(err.getMessage()),
                () -> System.out.println("User Mono is complete"));

        System.out.println("Press a key to end");
        System.in.read();

    }

}
package io.javabrains.reactiveworkshop;

import reactor.core.publisher.Flux;

import java.io.IOException;

public class Exercise8 {


    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumbersFluxWithException()

        // Print values from intNumbersFluxWithException and print a message when error happens
        // Handle the error
        ReactiveSources.intNumbersFluxWithException().subscribe(
                n -> System.out.println(n),
                err -> System.out.println(err.getMessage())
        );

        // Do something with the error, but pass the error to the subscriber.
        ReactiveSources.intNumbersFluxWithException()
                .doOnError(err -> System.out.println("On Error: " + err.getMessage()))
                .subscribe(n -> System.out.println(n));

        // Print values from intNumbersFluxWithException and continue on errors
        ReactiveSources.intNumbersFluxWithException()
                .onErrorContinue((err, event) -> System.out.println("On event " + event + " .Error: " + err.getMessage()))
                .subscribe(num -> System.out.println(num));

        // Print values from intNumbersFluxWithException and when errors
        // happen, replace with a fallback sequence of -1 and -2
        ReactiveSources.intNumbersFluxWithException()
                .onErrorResume(err -> Flux.just(-1, -2))
                .subscribe(System.out::println);

        System.out.println("Press a key to end");
        System.in.read();
    }

}

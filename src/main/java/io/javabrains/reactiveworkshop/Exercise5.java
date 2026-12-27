package io.javabrains.reactiveworkshop;

import org.jspecify.annotations.NonNull;
import org.reactivestreams.Subscription;
import reactor.core.publisher.BaseSubscriber;

import java.io.IOException;
import java.time.Duration;

public class Exercise5 {

    static void main() throws IOException {

        // Use ReactiveSources.intNumberFlux() and ReactiveSources.userMono()

        // Subscribe to a flux using the error and completion hooks
        ReactiveSources.intNumbersFlux().subscribe(
                event -> System.out.println("Success: " + event),
                err -> System.out.println("Error: " + err.getMessage()),
                () -> System.out.println("IntNumber subscribe is complete."));

        ReactiveSources.userMono().subscribe(
                e -> System.out.println(e),
                err -> System.out.println(err.getMessage()),
                () -> System.out.println("User Mono is complete"));

        // Subscribe to a flux using an implementation of BaseSubscriber
        ReactiveSources.intNumbersFlux().subscribe(new CustomSubscriber<>());


        System.out.println("Press a key to end");
        System.in.read();

    }

}

class CustomSubscriber<T> extends BaseSubscriber<T> {
    public void hookOnSubscribe(@NonNull Subscription subscription) {
        System.out.println("Custom subscriber subscribed.");
        request(1);
    }

    public void hookOnNext(@NonNull T event) {
        System.out.println("Processing event " + event.toString());
        try {
            Thread.sleep(Duration.ofSeconds(2));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        request(3);
    }
}
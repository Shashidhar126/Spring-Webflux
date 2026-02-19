package com.shashidhar.springwebflux_demo;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MonoFluxTest {
@Test
    public void testMono(){
        //Mono is a datatype in reactive programming that
    // represents a single value or an error that may occur in the future.
    // It is a part of the Reactor library, which is a popular implementation
    // of the Reactive Streams specification for Java.
        Mono<?> monoString = Mono.just("Shashidhar").
                then(Mono.error(new RuntimeException("Exception occured"))).log();//a publisher is created,It holds the value "Shashidhar"
    // ,Value ready → but not emitted
        monoString.subscribe(System.out::println,(e)->System.out.println(e.getMessage()));//publisher is subscribed to  a subscriber.which will emit the value
    // to the subscriber and print it to the console.


    }
    @Test
    public void testFlux(){
        Flux<String> fluxString = Flux.just("spring", "spring boot", "hibernate","microservices").
                concatWithValues("AWS").concatWith(Flux.error(new RuntimeException("Exception in flux"))).
                concatWithValues("cloud").log();
        fluxString.subscribe(System.out::println);

    }







}

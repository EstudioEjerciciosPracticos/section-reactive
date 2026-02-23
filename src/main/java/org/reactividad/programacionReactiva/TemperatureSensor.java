package org.reactividad.programacionReactiva;

import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class TemperatureSensor {
    static void main() throws InterruptedException {

        Observable<Long> interval = Observable.interval(1, TimeUnit.SECONDS);

        Observable<Double> temperatureStream = interval.map(
                _ -> {
                    double temp = 20 +  Math.random() * 15;
                    System.out.println("Temperatura actual: "+ temp);
                    return temp;
                }
        );

        temperatureStream
                .filter( temp -> temp > 30)
                .subscribe(
                item -> System.out.println("Alerta temperatura alta: " + item),
                error -> System.out.println(error.getMessage()),
                () -> System.out.println("Temperatura final")

        );

        Thread.sleep(10000);
    }
}

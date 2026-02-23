package org.reactividad.schedulers;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class Scheduler01 {
    static void main() throws InterruptedException {

        Observable.just("Hola")
                .subscribeOn(Schedulers.io())
                .doOnNext( item -> System.out.println( item + " Just: " + Thread.currentThread().getName() ) )
                .observeOn(Schedulers.computation())
                .map( s -> s + " Mundo!!")
                .doOnNext( item -> System.out.println( item + " Map: " + Thread.currentThread().getName() ) )
                .subscribe( s -> System.out.println("🥤 Resultado: " + s + " "+ Thread.currentThread().getName() ) );

        Thread.sleep(1000);
    }
}

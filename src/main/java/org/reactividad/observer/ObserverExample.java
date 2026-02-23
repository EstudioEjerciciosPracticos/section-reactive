package org.reactividad.observer;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.disposables.Disposable;

import java.util.Arrays;
import java.util.Objects;

public class ObserverExample {
    static void main() {

        Observable<String> courseStream = Observable.fromIterable(Arrays.asList("HTML","CSS", "Java",null, "JavaScript","TypeScript")
                .stream().filter(Objects::nonNull).toList());

        Observer<String> observer = new Observer<String>() {

            private Disposable disposable;

            @Override
            public void onSubscribe(@NonNull Disposable d) {
                this.disposable = d;
                System.out.println("Estoy utilizando el Observer");
            }

            @Override
            public void onNext(String s) {

                if(s.equalsIgnoreCase("Java")){
                    disposable.dispose();
                }else{
                    System.out.println("Recibí: " + s);
                }

            }

            @Override
            public void onError(@NonNull Throwable e) {
                System.out.println("Error: " + e.getMessage());
            }

            @Override
            public void onComplete() {
                System.out.println("Fin del Stream");
            }
        };

        courseStream.subscribe( observer );

        /*Observer<String> observer2 = new Observer<String>() {

            @Override
            public void onSubscribe(@NonNull Disposable d) {
                System.out.println("Estoy utilizando el Observer2");
            }

            @Override
            public void onNext(String s) {
                System.out.println("Soy el observer2 Recibí: " + s);
            }

            @Override
            public void onError(@NonNull Throwable e) {
                System.out.println("Error: " + e.getMessage());
            }

            @Override
            public void onComplete() {
                System.out.println("Fin del Stream Observer2");
            }
        };

        courseStream.subscribe( observer2 );*/

    }

}

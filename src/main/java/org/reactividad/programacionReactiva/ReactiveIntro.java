package org.reactividad.programacionReactiva;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.ObservableEmitter;
import io.reactivex.rxjava3.core.ObservableOnSubscribe;

import java.util.Scanner;

public class ReactiveIntro {
    static void main() {

        //Primer Ejemplo
      /*  Observable<String> courseStream = Observable.just("HTML","CSS", "Java","JavaScript","TypeScript");

        courseStream.subscribe(
             item -> System.out.println("Recibido: " + item),
             error -> System.out.println(error.getMessage()),
                () -> System.out.println("Finalizado...")
        );*/

        ObservableOnSubscribe subscribe = new ObservableOnSubscribe() {

            @Override
            public void subscribe(@NonNull ObservableEmitter emitter) throws Throwable {
                Scanner scanner = new Scanner(System.in);
                String input;
                while (true) {
                    System.out.println("Digite um nombre o 'salir' para dejar la app");
                    input = scanner.nextLine();
                    if (input.equalsIgnoreCase("salir")) {
                        break;
                    }
                    emitter.onNext(input);
                }
            }
        };

        Observable<String> names = Observable.create( subscribe );

        names.subscribe(
            item -> System.out.println("Name: " + item)
            /*error -> System.out.println(error.getMessage()),
            () -> System.out.println("Finalizado...")*/
        );
    }
}

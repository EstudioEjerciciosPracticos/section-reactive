package org.reactividad.programacionReactiva;

import io.reactivex.rxjava3.subjects.PublishSubject;

import java.util.Scanner;

public class ReactiveScanner {
    static void main() {
        PublishSubject<String> inputStream = PublishSubject.create();

        inputStream.subscribe(
                item -> System.out.println("Recibido: " + item),
                error -> System.out.println(error.getMessage()),
                () -> System.out.println("Finalizado...")
        );

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite un texto o 'salir' para terminar la app");

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("salir")) {
                inputStream.onComplete();
                break;
            }
            inputStream.onNext(input);
        }

        scanner.close();
    }
}

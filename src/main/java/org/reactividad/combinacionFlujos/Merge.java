package org.reactividad.combinacionFlujos;

import io.reactivex.rxjava3.core.Observable;
import org.reactividad.student.model.Student;

public class Merge {
    static void main() throws InterruptedException {
/*        Observable<String> students = Observable.just("William", "Felipe", "Nicolas", "Patricia").delay(1, TimeUnit.SECONDS);
        Observable<String> teachers = Observable.just("Profesor Martin", "Profesora Daniela", "Profesor Alexander",  "Profesor Samuel");


        Observable.merge(students, teachers).subscribe(System.out::println);

        Thread.sleep(2000);*/


/*        Observable<String> students = Observable.just("William", "Felipe", "Nicolas", "Patricia").delay(1, TimeUnit.SECONDS);
        Observable<String> teachers = Observable.just("Profesor Martin", "Profesora Daniela", "Profesor Alexander",  "Profesor Samuel");


        Observable.concat(students, teachers).subscribe(System.out::println);

        Thread.sleep(3000);*/

        Observable<String> students = Observable.just("William", "Felipe", "Nicolas", "Patricia");
        Observable<Integer> ages = Observable.just(65, 34, 5, 60);

        Observable.zip(students, ages, Student::new)
                .subscribe(System.out::println);


    }
}

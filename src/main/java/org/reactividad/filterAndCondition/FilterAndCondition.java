package org.reactividad.filterAndCondition;

import io.reactivex.rxjava3.core.Observable;

public class FilterAndCondition {
    static void main() {
        Observable<Integer> ages = Observable.just(10, 20, 30, 12, 18, 14, 60, 70, 20, 30);

//        ages.filter(age -> age >= 21)
//                .subscribe(System.out::println);

/*        ages.distinct()
                .subscribe(System.out::println);*/

        /*ages.take(3)
                .subscribe(System.out::println);*/

        ages.takeWhile(age -> age < 21)
                .subscribe(System.out::println);

    }


}

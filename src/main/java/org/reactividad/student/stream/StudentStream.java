package org.reactividad.student.stream;

import io.reactivex.rxjava3.subjects.PublishSubject;
import io.reactivex.rxjava3.subjects.Subject;
import org.reactividad.student.model.Student;

public class StudentStream {

    private final Subject<Student> subject = PublishSubject.<Student>create().toSerialized();

    public void publish(Student student) {
        subject.onNext(student);
    }

    public Subject<Student> getStream() {
        return subject;
    }

    public void complete() {
        subject.onComplete();
    }

    public void error(Throwable throwable) {
        subject.onError(throwable);
    }
}

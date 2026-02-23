package org.reactividad.student;

import org.reactividad.student.controller.StudentController;
import org.reactividad.student.service.StudentsService;
import org.reactividad.student.stream.StudentStream;
import org.reactividad.student.view.StudentConsoleView;

public class App {
    static void main() {
        //        stream.getStream().subscribe(
//                item -> System.out.println(item),
//                error -> System.out.println(error.getMessage()),
//                () -> System.out.println("Fin")
//        );
//
//        stream.publish(new Student("Gabriel", 45));
//        stream.publish(new Student("Ricardo", 33));
//
//        stream.complete();

        StudentStream stream = new StudentStream();
        StudentsService studentService = new StudentsService();
        StudentController studentController = new StudentController(stream, studentService);
        StudentConsoleView view = new StudentConsoleView(studentController);
        view.start();


    }
}

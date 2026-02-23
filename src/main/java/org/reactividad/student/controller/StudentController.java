package org.reactividad.student.controller;

import org.reactividad.student.model.Student;
import org.reactividad.student.service.StudentsService;
import org.reactividad.student.stream.StudentStream;

public class StudentController {
    private final StudentStream stream;
    private final StudentsService service;

    public StudentController(StudentStream stream, StudentsService service) {
        this.stream = stream;
        this.service = service;
//        this.service.subscribeTo(
//
//                stream.getStream()
//                        .flatMap(service::verifyStudent)
//                        .flatMap(student -> service.validateName(student)
//                                .onErrorResumeNext(throwable -> {
//                                    System.out.println("Error: " + throwable.getMessage());
//                                    return Observable.empty();
//                                })
//
//                        )
//        );
        this.service.subscribeTo(

                stream.getStream()
                        .flatMap(service::verifyStudent)
                        .flatMap(service::validateName)
                        .onErrorReturn(e -> new Student("Estudiante inválido", 0)));
    }

    public boolean processInput(String name, String ageInput){
        try{
            int age = Integer.parseInt(ageInput);
            stream.publish(new Student(name, age));
            return true;
        }catch (NumberFormatException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    public void finishInput(){
        stream.complete();
    }
}

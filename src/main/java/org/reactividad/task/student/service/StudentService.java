package org.reactividad.task.student.service;

import org.reactividad.task.student.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getAll() {
        return students;
    }
}

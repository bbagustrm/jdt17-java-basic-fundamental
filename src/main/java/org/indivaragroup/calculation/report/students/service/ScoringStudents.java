package org.indivaragroup.calculation.report.students.service;

import org.indivaragroup.calculation.report.students.dto.Student;

public class ScoringStudents {

    static Student[] listStudents = {
            new Student("student1", 68),
            new Student("student2", 80),
            new Student("student3", 92),
            new Student("student4", 100),
            new Student("student5", 70),
    };

    public void getScoring() {
        for (var i = 0; i < listStudents.length; i++) {
            System.out.println(
                    listStudents[i].getName() + " -> " + listStudents[i].checkGrade()
            );
        }
    }
}

package org.indivaragroup.calculation.report.students.dto;

public class Student {
    String name;
    int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getGrade() {
        return grade;
    }
    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String checkGrade(){
        if (grade < 0 || grade > 100) return "Invalid grade";
        if (grade == 100) return "jago banget";
        if (grade >= 90) return "belom jago banget tapi jago aja";
        if (grade >= 70) return "dia b aja";

        return "perlu belajar lagi";
    }
}

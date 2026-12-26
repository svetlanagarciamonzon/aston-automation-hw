package org.example.Lesson_6_1;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private String name;
    private int group, course;
    private Map<String, Double> grades = new HashMap<>();

    public Student(String name, int group, int course) {
        this.name = name;
        this.group = group;
        this.course = course;
    }

    public void addGrade(String subject, double grade) {
        grades.put(subject, grade);
    }

    public int getCourse() {
        return course;
    }

    public int getGroup() {
        return group;
    }

    public String getName() {
        return name;
    }

    public void passToNextCourse() {
        course++;
    }

    public double averageGrade() {
        if (grades.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Map.Entry<String, Double> m : grades.entrySet()) {
            sum += m.getValue();
        }
        return sum / grades.size();
    }
}
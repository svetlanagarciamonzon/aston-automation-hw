package org.example.Lesson_6_1;

import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        Student s1 = new Student("Nikolay", 392, 3);
        s1.addGrade("Math", 4.0);
        s1.addGrade("History", 5.0);
        s1.addGrade("English", 4.0);
        s1.addGrade("PE", 3.0);
        s1.addGrade("Chemistry", 4.0);
        s1.addGrade("Russian", 4.0);
        s1.addGrade("IT", 5.0);

        Student s2 = new Student("Anna", 391, 4);
        s2.addGrade("Math", 3.0);
        s2.addGrade("History", 4.0);
        s2.addGrade("English", 3.0);
        s2.addGrade("PE", 5.0);
        s2.addGrade("Chemistry", 4.0);
        s2.addGrade("Russian", 4.0);
        s2.addGrade("IT", 4.0);

        Student s3 = new Student("Igor", 393, 1);
        s3.addGrade("Math", 4.0);
        s3.addGrade("History", 5.0);
        s3.addGrade("English", 5.0);
        s3.addGrade("PE", 5.0);
        s3.addGrade("Chemistry", 5.0);
        s3.addGrade("Russian", 4.0);
        s3.addGrade("IT", 5.0);

        Student s4 = new Student("Vladislav", 453, 1);
        s4.addGrade("Math", 0.0);
        s4.addGrade("History", 0.0);
        s4.addGrade("English", 0.0);
        s4.addGrade("PE", 0.0);
        s4.addGrade("Chemistry", 0.0);
        s4.addGrade("Russian", 0.0);
        s4.addGrade("IT", 0.0);

        Student s5 = new Student("Irina", 282, 2);
        s5.addGrade("Math", 3.0);
        s5.addGrade("History", 3.0);
        s5.addGrade("English", 3.0);
        s5.addGrade("PE", 5.0);
        s5.addGrade("Chemistry", 3.0);
        s5.addGrade("Russian", 3.0);
        s5.addGrade("IT", 3.0);

        Student s6 = new Student("Petr", 101, 2);

        Set<Student> students = new HashSet<Student>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
        students.add(s6);

        printStudents(students, 1);
        printStudents(students, 2);
        printStudents(students, 3);
        printStudents(students, 4);
        printStudents(students, 5);

        removeStudent(students);
        passCourseStudent(students);
        System.out.println();

        printStudents(students, 1);
        printStudents(students, 2);
        printStudents(students, 3);
        printStudents(students, 4);
        printStudents(students, 5);
    }

    public static void removeStudent(Set<Student> students) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.averageGrade() < 3) {
                it.remove();
            }
        }
    }

    public static void passCourseStudent(Set<Student> students) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.averageGrade() >= 3) {
                s.passToNextCourse();
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        String names = "";
        for (Student s : students) {
            if (s.getCourse() == course) {
                names += s.getName() + " ";
            }
        }
        System.out.println("Course " + course + ": " + names);
    }
}
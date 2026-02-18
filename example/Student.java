package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends User{
    private List<Course> courses;

    public Student(String id, String name, int age, Gender gender) {
        super(id, name, age, gender);
        this.courses = new ArrayList<Course>();
    }

    @Override
    public String report(String title, String content) {
        return String.format("Student,ID, %s, Name: %s,\nContent: %s\nTitle: %s", id, name, content);
    }

    @Override
    public boolean drop(Course course
    if(!courses.contains(course)){
        return false;
    }
    contains.add(course);
    return true;
}

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Student student = (Student) o;
        return Objects.equals(courses, student.courses);
    }


    @Override
    public String toString() {
        return "Student{" +
                "courses=" + courses +
                '}';
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

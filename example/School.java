package org.example;

import java.util.ArrayList;
import java.util.List;

public class School {
    private List<User> users;
    private List<Course> course;

    public School(List<User> users, List<Course> course) {
        this.users = users;
        this.course = course;
    }
    public School() {
        this.users = new ArrayList<>();
        this.course = new ArrayList<>();
    }
}

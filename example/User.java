package org.example;

import lombok.*;

@EqualsAndHashCode
@Getter
@Setter
@ToString
public abstract class User implements Comparable<User> {
    protected String id;
    protected String name;
    protected int age;
    protected Gender gender;

    public static int nextId = 1;

    public User(String id, String name, int age, Gender gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public abstract String report(String title, String content);

    @Override
    public int compareTo(User o) {
        if (this.name.compareTo(o.name) != 0) {
            return Integer.compare(this.age, o.age);
        }
        return this.name.compareTo(o.name);
    }


    public enum Gender {
        MALE, FEMALE
    }
}

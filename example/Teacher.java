package org.example;

import java.util.Objects;

public class Teacher extends User implements Payable{
    private int workExperience;
    private static double[] salaries ={1,2,3,4,5,6,7,8};

    public Teacher(String id, String name, int age, Gender gender, int workExperience) {
        super(id, name, age, gender);
        this.workExperience = workExperience;
    }

    @Override
    public String report(String title, String content) {
        return "";
    }
    @Override
    public double calcSalary() {
        return salaries[Math.min(workExperience, 10)];
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Teacher teacher = (Teacher) o;
        return workExperience == teacher.workExperience;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "workExperience=" + workExperience +
                '}';
    }

    public int getWorkExperience() {
        return workExperience;
    }

    public void setWorkExperience(int workExperience) {
        this.workExperience = workExperience;
    }


}

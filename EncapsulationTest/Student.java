package EncapsulationTest;

public class Student {
    private String name;
    private int studentId;
    private double gpa;

    public Student(String name, int studentId, double gpa) {
        this.name = name;
        this.studentId = studentId;
        this.gpa = gpa;

    }

    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;

    }

    public double getGpa() {
        return gpa;

    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }

    public boolean isHonorStudent() {
        return gpa >= 3.5;
    }

    public String getGrade() {
        if (gpa >= 3.5)
            return "A";
            else if (gpa >= 3.0) return "B";
            else if (gpa >= 2.5) return "C";
            else if (gpa >= 2.0) return "D";
            else return "F";

        }

    }


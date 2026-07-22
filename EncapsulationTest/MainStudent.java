package EncapsulationTest;

public class MainStudent {
    public static void main(String[] args) {
        Student s1 = new Student("Aishan", 151, 4.0);
        Student s2 = new Student("Gulshan", 152, 3.5);
        Student s3 = new Student("Nurkhan", 153, 1.0);

        System.out.println("Name: " + s1.getName() + ", Grade: " + s1.getGrade() + ", Honor: " + s1.isHonorStudent());
        System.out.println("Name: " + s2.getName() + ", Grade: " + s2.getGrade() + ", Honor: " + s2.isHonorStudent());
        System.out.println("Name: " + s3.getName() + ", Grade: " + s3.getGrade() + ", Honor: " + s3.isHonorStudent());
    }

}

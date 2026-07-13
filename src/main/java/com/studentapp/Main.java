package com.studentapp;

public class Main {

    public static void main(String[] args) {
        System.out.println("*********** Student Management System **********");
        System.out.println("*********** Welcome **********");
        System.out.println();

        Student s1=new Student("Hans", 25, "S-56");
        s1.enrollCourse("Java");
        s1.enrollCourse("Devops");
        s1.enrollCourse("Springboot");
        s1.printStudentInfo();
        System.out.println();

        Student s2=new Student("Peter", 26, "S-58");
        s2.enrollCourse("Java");
        s2.enrollCourse("DSA");
        s2.enrollCourse("Microservices");
        s2.printStudentInfo();
        System.out.println();

        Student s3=new Student("Klaus", 30, "S-60");
        s3.enrollCourse("DSA");
        s3.enrollCourse("Devops");
        s3.enrollCourse("Hibernate");
        s3.printStudentInfo();
        System.out.println();
    }

}

package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {

    private static List<Student> studentList;

    public static void main(String[] args) {
        System.out.println("*********** Student Management System **********");
        System.out.println("*********** Welcome **********");
        System.out.println();
        studentList=new ArrayList<>();

        Student s1=new Student("Hans", 25, "S-56");
        s1.enrollCourse("Java");
        s1.enrollCourse("Devops");

        Student s2=new Student("Peter", 26, "S-58");
        s2.enrollCourse("Java");
        s2.enrollCourse("DSA");

        Student s3=new Student("Klaus", 30, "S-60");
        s3.enrollCourse("DSA");
        s3.enrollCourse("Devops");

        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);

        System.out.println();
        Student student=findStudentById("S-10");
        System.out.println(student);

        sortByName();
    }

    private static void sortByName() {
//        Comparator<Student> studentComparator=new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return o1.getName().compareTo(o2.getName());
//            }
//        };

        Comparator<Student> studentComparator=(o1, o2)->o1.getName().compareTo(o2.getName());

        Collections.sort(studentList, studentComparator);
        System.out.println(studentList);
    }

    public static Student findStudentById(String studentId)
    {
        Student result = null;
        try{
            result=studentList.stream().filter(s->s.getStudentId().equalsIgnoreCase(studentId)).findFirst()
                    .orElseThrow(()->new RuntimeException("No data found."));
        }catch (RuntimeException e)
        {
            System.err.println("Student with Id " + studentId + " not found!!");
        }

        return result;
    }

}

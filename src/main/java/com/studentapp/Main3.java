package com.studentapp;

import java.util.*;

public class Main3 {

    private static List<Student> studentList;

    public static void main(String[] args) {
        System.out.println("*********** Student Management System **********");
        System.out.println("*********** Welcome **********");
        System.out.println();
        studentList=new ArrayList<>();

        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter Student Name...");
        String name=scanner.next();
        System.out.println("You have entered the name " + name);
        System.out.println("Enter Student Age...");
        int age=scanner.nextInt();
        System.out.println("You have entered age " + age);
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

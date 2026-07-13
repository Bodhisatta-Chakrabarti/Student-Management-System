package com.studentapp;

import java.util.*;

public class Main4 {

    private static List<Student> studentList;
    private static Scanner scanner;

    public static void main(String[] args) {
        System.out.println("*********** Student Management System **********");

        System.out.println();
        studentList=new ArrayList<>();
        scanner=new Scanner(System.in);

        while(true)
        {
            System.out.println("*********** Welcome **********");
            System.out.println("Select An Option...");
            System.out.println("1. Register A Student");
            System.out.println("2. Find Student With Student Id");
            System.out.println("3. List All Student Information");
            System.out.println("4. List Student Info In Sorted Order");
            System.out.println("5. Exit");

            int option=scanner.nextInt();
            switch (option)
            {
                case 1:
                    enrollStudent(scanner);
                    break;
                case 2:
                    findStudentById(scanner);
                    break;
                case 3:
                    printAllStudentData();
                    break;
                case 4:
                    sortByName();
                    break;
                case 5:
                    exit();
                    break;
                default:
                    System.out.println("Invalid option selected...");
            }
        }

    }

    private static void exit() {
        System.out.println("Signing off..");
        System.exit(0);
    }

    private static void printAllStudentData() {
        if (!studentList.isEmpty())
        {
            System.out.println("Print all student data");
            for(Student student:studentList)
            {
                student.printStudentInfo();
            }
        }
        else
        {
            System.err.println("Student list is empty");
        }

    }

    private static void findStudentById(Scanner scanner) {
        Student student = null;
        System.out.println("Enter the student id");
        String studentId=scanner.next();
        try{
            student=studentList.stream().filter(s->s.getStudentId().equalsIgnoreCase(studentId)).findFirst()
                    .orElseThrow(()->new RuntimeException("No data found."));
        }catch (RuntimeException e)
        {
            System.err.println("Student with Id " + studentId + " not found!!");
        }

        student.printStudentInfo();
    }

    private static void enrollStudent(Scanner scanner) {
        System.out.println("Enter student name");
        String studentName=scanner.next();

        System.out.println("Enter student age");
        int studentAge=scanner.nextInt();

        System.out.println("Enter student id");
        String studentId=scanner.next();

        Student newStudent=new Student(studentName, studentAge, studentId);
        studentList.add(newStudent);
        System.out.println("Student added successfully");

        while (true)
        {
            System.out.println("Enter the course to be enrolled!! Type Done to exit");
            String courseName=scanner.next();
            if (courseName.equalsIgnoreCase("Done"))
            {
                break;
            }
            newStudent.enrollCourse(courseName);
            System.out.println("Enrolled to course " + courseName);
        }

        newStudent.printStudentInfo();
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
        printAllStudentData();
    }

}

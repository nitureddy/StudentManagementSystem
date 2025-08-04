package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {
	
	private static List<Student> studentList;
	private static Scanner scanner;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.out.println("************Student Management System*************");
		studentList=new ArrayList<Student>();
		
		scanner=new Scanner(System.in);

		while(true) {
			System.out.println("************Welcome*************");

		System.out.println("select an option");

		System.out.println("1.Register as student");
		System.out.println("2. Find studnet with studentid");
		System.out.println("3. List all Student Information");
		System.out.println("4. List Student Information in sorted order");
		System.out.println("5. Exit");
		
		int option=scanner.nextInt();
		
         switch(option) {
         
         case 1:
        	 enrollStudent(scanner);
        	 break;
          case 2:
        	  findstudentbyId(scanner);
         	  break;
           case 3: printAllstudentsData();
               break;
           case 4: sortByName();
           			break;
           case 5: 
        	   exit();
           		break;
         default    :System.out.println("invalid option selected please enter between 1 to 5");
         }
		}
		
		

	}

		private static void exit() {
			System.exit(0);
			System.out.println("---------------Well Done-----------------");

	}

		private static void printAllstudentsData() {
			
			if(studentList.size()>0) {
			System.out.println("---------------Print all student data------------------");
			for (Student student :studentList){
				student.printstudentinfo();
			}
			System.out.println("---------------------------------");

			}else
			{
				System.out.println("-------No student record found--------------------------");

			}
	}

		private static void findstudentbyId(Scanner scanner2) {
			Student studentFound=null;
			System.out.println("-------Enter Studnet id--------------------------");
			String studentId=scanner2.next();
			try {
			studentFound=studentList.stream().filter(x -> x.getStudentid().equalsIgnoreCase(studentId))
			.findFirst()
			.orElseThrow(() -> new RuntimeException("No adat found!!"));
			
			}
			catch(RuntimeException e) {
				System.err.println("student with id"+studentId+"not found");

			}
			
			studentFound.printstudentinfo();
		}

		private static void enrollStudent(Scanner scanner2) {
		// TODO Auto-generated method stub
		System.out.println("enter student name");
		String studentname=scanner2.next();
		System.out.println("enter student age");
		int studentage=scanner2.nextInt();
		System.out.println("enter student id");
		String studentid=scanner2.next();
		Student newStudent =new Student(studentname,studentage,studentid);
		studentList.add(newStudent);
		System.out.println("Studnet added succesfully");
		while(true){
		System.out.println("Enter the course to be enrolled succesfully");
		String course=scanner2.next();
		if(course.equalsIgnoreCase("done")) {
			break;
		}
		newStudent.enrollCourse(course);
		}
		//System.out.println("Enrolledto course");
		newStudent.printstudentinfo();
	}

		private static void sortByName() {
		
		Comparator<Student> studentCompartor=new  Comparator<Student>() {
						
			public int compare(Student o1,Student o2) {
				return o1.getName().compareTo(o2.getName());
				
			}
		};
		
		Collections.sort(studentList,studentCompartor);
			
		printAllstudentsData();
		

			
			
	}

		public static Student serachStudentId(String studentid) {
			Student result=null;
			try {
			result=studentList.stream().filter(x -> x.getStudentid().equalsIgnoreCase(studentid))
			.findFirst()
			.orElseThrow(() -> new RuntimeException("No adat found!!"));
			
			}
			catch(RuntimeException e) {
				System.err.println("student with id"+studentid+"not found");

			}
			
			return result;
		}
		
	}



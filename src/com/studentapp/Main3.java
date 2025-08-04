package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main3 {
	
	private static List<Student> studentList;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.out.println("************Student Management System*************");
		System.out.println("************Welcome*************");
		studentList=new ArrayList<Student>();
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter student name.....");
		String name=scanner.next();// to read string from console
		
		System.out.println(" student name....."+name);

		System.out.println("enter student age.....");
		int age=scanner.nextInt();// to read int 
		
		System.out.println(" student age....."+age);
		
	}

		private static void sortByName() {
		
		Comparator<Student> studentCompartor=new  Comparator<Student>() {
						
			public int compare(Student o1,Student o2) {
				return o1.getName().compareTo(o2.getName());
				
			}
		};
		
		Collections.sort(studentList,studentCompartor);
			
		System.out.println("studentList"+studentList);

			
			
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



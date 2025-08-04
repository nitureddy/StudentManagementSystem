package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {
	
	private static List<Student> studentList;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.out.println("************Student Management System*************");
		System.out.println("************Welcome*************");
		studentList=new ArrayList<Student>();
		
		Student s1;		
		s1=new Student("Suni redy",22,"S-123");
		System.out.println(s1);
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("Devops");
		s1.enrollCourse("C#");
		
		Student s2;		
		s2=new Student("santosh redy",25,"S-12");
		s2.enrollCourse("Java");

		Student s3;		
		s3=new Student("uday redy",21,"S-123");
		s3.enrollCourse("DSA");
		
		Student s4;		
		s4=new Student("pritesh",21,"S-1263");
		s4.enrollCourse("DSA");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);

		System.out.println(studentList);
		
		Student result=serachStudentId("S-12");
		System.out.println("result "+result);
		sortByName();
		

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



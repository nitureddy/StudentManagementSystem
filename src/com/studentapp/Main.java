package com.studentapp;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.out.println("************Student Management System*************");
		System.out.println("************Welcome*************");

		Student s1;		
		s1=new Student("Suni redy",22,"S-123");
		System.out.println(s1);
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");

		s1.enrollCourse("Devops");
		s1.enrollCourse("C#");
		//System.out.println(s1);

		s1.printstudentinfo();
		
		Student s2;		
		s2=new Student("santosh redy",25,"S-12");
		s2.enrollCourse("Java");
		s2.printstudentinfo();

		Student s3;		
		s3=new Student("uday redy",21,"S-123");
		s3.enrollCourse("DSA");
		s3.printstudentinfo();

	}

}

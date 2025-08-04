package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;

	private int age;

	private String studentid;

	public List<String> courses;

	public Student(String name, int age, String studentid) {
		super();
		if (validateage(age) && validatename(name) && validateStudentid(studentid)) {
			this.name = name;
			this.age = age;
			this.studentid = studentid;
			courses = new ArrayList<String>();
		}
	}

	private boolean validateStudentid(String studentid) {
		String stdentIdRegex = "S-[0-9]+$";
		Pattern stuendidpattern = Pattern.compile(stdentIdRegex);
		Matcher studentidMatecher = stuendidpattern.matcher(studentid);
		if (studentidMatecher.matches()) {
			return true;
		} else {
			System.err.println("invalid id");
		}
		return false;

	}

	public void enrollCourse(String course) {
		 if (courses == null) {
		        courses = new ArrayList<>();
		    }
		if (validateCourse(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("enrolled course " + courses + "");

			} else {
				System.out.println("studnet alredy enrolled course " + course + "");

			}
		}
	}

	public void printstudentinfo() {
		System.out.println("============Studnet info===========");
		System.out.println("name" + name);
		System.out.println("age" + age);
		System.out.println("studentid" + studentid);
		System.out.println("course" + courses);

		System.out.println();

	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentid=" + studentid + ", courses=" + courses + "]";
	}

	// Validation methods,like constructor validating invalid values and the assign

	public boolean validateage(int age) {

		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("invalid age" + age);

			return true;

		}
	}

	public boolean validatename(String name) {

		String nampattern = "^[a-zA-Z\\s]+$";
		Pattern namepattern = Pattern.compile(nampattern);
		Matcher nameMatcher = namepattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("invalid name");
			return false;
		}

	}

	public boolean validateCourse(String course) {

		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Devops")) {
			return true;

		} else {
			System.out.println("invalid course name " + course + "");
			return false;

		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentid() {
		return studentid;
	}

	public List<String> getCourses() {
		return courses;
	}

}

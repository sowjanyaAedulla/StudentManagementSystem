package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();
		}
	}

	public void enrollCourse(String course) {
		if (validateCourse(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to " + course + " successfully!!");

			} else {
				System.err.println("Student is already enrolled to the course:-" + course);
			}

		}
	}

	
	public void printStudentInfo() {
		System.out.println("=========Student Information===========");
		System.out.println("Student Name: " + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student Id: " + studentId);
		System.out.println("Enrolled for: " + courses);

	}


	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	public boolean validateAge(int age) {
		if (age >= 18 && age <= 30) {
			return true;
		} else {
			System.err.println("Invalid age , Student age must be between 18 and 35");
			return false;

		}

	}

	public boolean validateName(String name) {
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern patternName = Pattern.compile(nameRegex);
		Matcher matcherName = patternName.matcher(name);
		if (matcherName.matches()) {
			return true;

		} else {
			System.err.println("Enter correct name");
			return false;
		}
	}

	public boolean validateStudentId(String studentId) {
		String studentIDRegex = "15621A0\\d+$";
		Pattern idPattern = Pattern.compile(studentIDRegex);
		Matcher idmatcher = idPattern.matcher(studentId);
		if (idmatcher.matches()) {
			return true;
		} else {
			System.err.println("Enter correct ID");
			return false;
		}

	}

	public boolean validateCourse(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps")) {
			return true;

		} else {
			System.err.println("Invalid Course selected, Please select corese from the list [Java,DSA,DevOps]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

}

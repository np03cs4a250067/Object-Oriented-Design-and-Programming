package com.student;
import java.util.ArrayList;

public class StudentManagement {
	static ArrayList<String> students = new ArrayList<>();
	public static void main(String[] args) {
		System.out.println("Welcome to Student Management System");
		System.out.println("-------------------------");
		addStudent("Himal");
		addStudent("Ankit");
		addStudent("Prakriti");
		
		searchStudent("Anurag");
		displayInfo();
		deleteStudent("Ram");
	}
	public static void addStudent(String name) {
		
		students.add(name);
		System.out.println(name+" Added succesfully.");
	}
	public static void displayInfo() {
		System.out.println("Student List:");
		
		for(String student:students) {
			System.out.println(student);
		}
	}
<<<<<<< HEAD
	public static void searchStudent(String name) {
		if(students.contains(name)) {
			System.out.println(name+" found.");
		}
		else {
			System.out.println(name+" not found.");
=======
	public static void deleteStudent(String name) {
		if(students.remove(name)) {
			System.out.println(name+" Delete Successfully!");
		}
		else {
			System.out.println(name+" Record not found.");
>>>>>>> feature-delete
		}
	}
}

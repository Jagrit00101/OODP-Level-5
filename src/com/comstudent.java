package com;
import java.util.ArrayList;

public class comstudent {
	static ArrayList<String> students = new ArrayList<>();
	
	public static void main(String[] args) {
		System.out.println("welcome to Student Management System");
		System.out.println("-------------------------");
		
		addStudent("Jagrit");
		addStudent("Anna mujhey dard key kabil bana diya");
		addStudent("meowww");
		
		displayInfo();
		deleteStudent("Jagrit");
		
		
	}
	
	public static void addStudent(String name) {
		students.add(name);
		System.out.println(name+" added succesfully");
		
		
	}
	public static void displayInfo() {
		System.out.println("Student id:");
		for(String student: students) {
			System.out.println(student);
		}
	}
	public static void deleteStudent(String name) {
		if(students.remove(name)) {
			System.out.println(name+" record deleted succesfully");
		}
		else {
			System.out.println(name+" record not found.");
			
		}
	}

}


//public static void searchStudent(String name) {
//	if(students.contains(name)) {
//		System.out.println(name+" found.");
//	}
//	else {
//		System.out.println(name+" not found.");
//		
//	}
//}

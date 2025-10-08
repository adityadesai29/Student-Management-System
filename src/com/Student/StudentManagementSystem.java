package com.Student;

import java.util.Scanner;
class Student {
	public  int id;
	public  String name;
	public int marks;
	
	public Student(int id, String name, int marks) {
		this.id=id;
		this.name=name;
		this.marks=marks;
		
	}
	void display() {
		System.out.println("ID: "+ id + ", Name: "+ name + ", Marks: "+ marks );
	}
	
}

public class StudentManagementSystem  {

	
	private static final int MAX_STUDENTS = 50;
	private static Student[] students = new Student[MAX_STUDENTS];
	private static int count = 0;
	
	public static void main(String args[]) {
	
	Scanner sc = new Scanner(System.in);
		
	int choice;
	
	do {
		System.out.println("\n=== Student Management System ===");
		System.out.println("1. Add Student");
		System.out.println("2. Display Students");
		System.out.println("3. Search student by ID");
		System.out.println("4. Update Marks");
		System.out.println("5. Delete Student");
		System.out.println("6. Exit");
		System.out.println("Enter Your Choice");
		
		choice = sc.nextInt();
		switch (choice) {
		case 1:
			addStudents(sc);
			break;
		case 2:
			displayStudents();
			break;
		case 3:
			searchStudents(sc);
			break;
		case 4:
			updateMarks(sc);
			break;
		case 5:
			deleteStudents(sc);
			break;
		case 6:
			System.out.println("Exiting... Thank You!");
			break;
		default:
			System.out.println("Invalid choice try again.");
		}
		
	}
	while(choice!=6);
	sc.close();
		
	}
	
	private static void addStudents(Scanner sc) {
		if(count>=MAX_STUDENTS) {
			System.out.println("Cannot add more students");
			return;
		}
		System.out.println("Enter ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter Marks: ");
		int marks = sc.nextInt();
		
		students [count++] = new Student(id, name, marks);
		
		System.out.println("Student added successfully!");
	}
	
	private static void displayStudents() {
		if(count==0) {
			System.out.println("No student to display");
			return;
		}
		System.out.println("\n Student List");
		for(int i=0; i<count; i++) {
			students[i].display();
		}
	}
	
	private static void searchStudents(Scanner sc) {
		
		System.out.println("Enter Student ID to search");
		int id = sc.nextInt();
		for(int i=0; i<count; i++) {
			if(students[i].id==id) {
				System.out.println("Student Found:");
				students[i].display();
				return;
				
			}
		}
		
	}
	
	private static void updateMarks(Scanner sc) {
		System.out.println("Enter Student ID to enter marks");
		int id = sc.nextInt();
		for(int i=0; i<count; i++) {
			if(students[i].id==id) {
				System.out.println("Enter new Marks");
				int newMarks = sc.nextInt();
				students[i].marks=newMarks;
				System.out.println("Marks Updated successfully!");
				return;
			}
			
		}
		System.out.println("Student not found");
		
	}
	private static void deleteStudents(Scanner sc) {
		System.out.println("Enter Student ID to delete");
		int id = sc.nextInt();
		for(int i=0; i<count; i++) {
			if(students[i].id==id) {
				for(int j=i; j<count-1; j++) {
					students[j]=students[j+1];
				}
			students[--count]=null;
			System.out.println("Student deleted successfully!");
			return;
			}
		}
		System.out.println("Student not found!");
	}

}

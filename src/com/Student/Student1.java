package com.Student;

import java.util.Scanner;

class Student1 {
	private int id;
	private String name;
	private int marks;
	
	public Student1(int id, String name, int marks) {
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	
	public int getID() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getMarks() {
		return marks;
	}
	
	public void display() {
		System.out.println("ID: "+id + " Name: "+name+ " Marks: "+ marks );
	}
	
	private static final int MAX_STUDENTS = 50;
	private static Student1[] students = new Student1[MAX_STUDENTS];
	private static int count = 0;
	
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		int choice=0;
		
		do {
			System.out.println("STUDENT MANAGEMENT SYSTEM");
			System.out.println("1. Add Student");
			System.out.println("2. Display Student");
			System.out.println("3. Search Student by ID");
			System.out.println("4. Update Marks of Student");
			System.out.println("5. Delete Student Record");
			System.out.println("6. Exit");
			
			choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				addStudent(sc);
				break;
			case 2:
				displayStudents();
				break;
			
			case 3:
				searchStudent(sc);
				break;
			
			case 4:
			    updateMarks(sc);
			    break;
			    
			case 5:
				deleteStudent(sc);
				break;
				
			case 6:
				System.out.println("Successfully Exit!");
				break;
				
			default:
				System.out.println("please enter valid number");
				
			}
			
		}
		while(choice!=6);
		sc.close();
		
		
		
	}
	private static void addStudent(Scanner sc) {
		if(count>MAX_STUDENTS) {
			System.out.println("Cannot add more students");
		}
		System.out.println("Enter ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter Marks: ");
		int marks = sc.nextInt();
		
		students [count++] = new Student1(id, name, marks);
		System.out.println("Student Added Successfully!");
		
	}
	
	private static void displayStudents() {
		if(count==0) {
			System.out.println("List Empty");
		}
		else {
			System.out.println("\nList of Students");
			for(int i=0; i<count; i++) {
				students[i].display();
			}
		}
	}
	private static void searchStudent(Scanner sc) {
		int id = sc.nextInt();
		for(int i=0; i<count; i++) {
			if(students[i].id==id) {
				System.out.println("Student Found");
				students[i].getID();
				students[i].getName();
				students[i].getMarks();
			}
		}
		
	}
	private static void updateMarks(Scanner sc) {
		System.out.println("Enter ID");
		int id = sc.nextInt();
		for(int i=0; i<count; i++) {
			if(students[i].id==id)
				System.out.println("Enter marks");
			    int newMarks = sc.nextInt();
			    students[i].marks=newMarks;
			    System.out.println("Marks updated successfully!");
		}
		
	}
	private static void deleteStudent(Scanner sc) {
		System.out.println("Enter ID to Delete Student");
		int id = sc.nextInt();
		for(int i=0; i<count; i++) {
			if(students[i].id==id) {
				for(int j=i; j<count-1; j++) {
					students[j]=students[j+1];
				}
			students[--count]=null;
			System.out.println("Student data deleted");
				
			}
			System.out.println("Student not found");
		}
		
	}
}

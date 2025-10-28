package org.ictkerala.assessment;

import java.util.Scanner;

//To read the details and marks of student and generate a report card
public class ReportMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String name;
		int rollno,m1,m2,m3,m4,m5;
		System.out.println("Enter Student Name: ");
		name=sc.nextLine();
		System.out.println("Enter Roll Number: ");
		rollno=sc.nextInt();
		System.out.println("Enter marks in five subjects: ");
		m1=sc.nextInt();
		m2=sc.nextInt();
		m3=sc.nextInt();
		m4=sc.nextInt();
		m5=sc.nextInt();
		ReportCard rc= new ReportCard(name,rollno,m1,m2,m3,m4,m5);
		rc.calcGrade();
		rc.displayResult();
		sc.close();

	}

}

package org.ictkerala.assessment;

//To calculate and display total marks,average and grade of a student
public class ReportCard {
	
	String name;
	int rollno, m1,m2,m3,m4,m5,total=0;
	double avg=0;
	String grade;
	
	ReportCard(String name,int rollno,int m1,int m2,int m3,int m4,int m5) {
		this.name=name;
		this.rollno=rollno;
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;
		this.m4=m4;
		this.m5=m5;
	}
	
	public void calcGrade() {
		total=m1+m2+m3+m4+m5;
		avg=total/5;
		if(avg>=90)
			grade="A+";
		else if(avg>=80)
			grade="A";
		else if(avg>=70)
			grade="B";
		else if(avg>=60)
			grade="C";
		else if(avg>=50)
			grade="D";
		else
			grade="F";
	}

	public void displayResult()
	{
		System.out.println("Student Name: "+name );
		System.out.println("Roll Number: "+rollno);
		System.out.println("Total Marks: "+total);
		System.out.println("Average Marks: "+avg);
		System.out.println("Grade: "+grade);
	}
	
	
	
}

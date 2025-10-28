package org.ictkerala.assessment;
//Read the details of customer and generate electricity bill based on the units consumed
import java.util.Scanner;

public class ElectricityMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String name;
		int id,units;
		System.out.println("Enter Customer Name: ");
		name=sc.nextLine();
		System.out.println("Enter Customer ID: ");
		id=sc.nextInt();
		System.out.println("Enter Number of units consumed: ");
		units=sc.nextInt();
		sc.nextLine();
		if(units<1 || units>10000)
			System.out.println("Invalid! Units must be in the range 1-10000");
		else
		{	
			ElectricityBill b=new ElectricityBill(name,id,units);
			b.calcBill();
			b.display();
		
		}
		sc.close();
	}

}

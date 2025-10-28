package org.ictkerala.assessment;

//To calculate the monthly bill for customers based on their units consumed
public class ElectricityBill {
	
	String name;
	int id,units;
	double total,discount=0;
	ElectricityBill(String name,int id,int units) {
		this.name=name;
		this.id=id;
		this.units=units;
	}
	
	public void calcBill() {
		
	
	if(units<=100)
		total=units*5;
	else if(units<=300)
		total= 100*5 + (units-100)*7 ;
	else
		total= 100*5 + 200*7 + (units-300)*10;
	
	if(total>2000)
		discount= 0.05*total;
	total=total-discount;
	}
	public void display()
	{
		System.out.println("Customer Name: " +name);
		System.out.println("Customer ID: "+id);
		System.out.println("Units Consumed: "+units);
		System.out.println("Total Bill: "+total);
	}
}

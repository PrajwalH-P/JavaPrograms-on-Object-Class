package com.rc.objectclass;

public class Employee {
	int id;
	String name;
	

	public Employee(int id, String name) {
		
		this.id = id;
		this.name = name;
	}
	public String toString() 
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println();
	return "";
	}
	@Override
	public boolean equals(Object o) {
		Employee e = (Employee) o;
		return this.id == e.id && this.name == e.name;
	}
	
public static void main(String[] args) {
	Employee e1= new Employee(10,"Ram");
	System.out.println(e1.toString());
	Employee e2 = new Employee(20,"Ramesh");
	System.out.println(e2);
	
	System.out.println(e1);
	System.out.println(e1.equals(e2));

}}

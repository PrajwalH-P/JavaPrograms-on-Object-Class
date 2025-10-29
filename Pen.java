package com.rc.objectclass;

public class Pen {
double price;

public Pen(double price) {
	this.price = price;
}

@Override
public String toString() {
	return "Pen Price:"+this.price;
}

@Override
public boolean equals(Object o) {
	if(o instanceof Pen) {
		Pen p = (Pen)o;
	return this.price == p.price;	
	}
	return false;
}
public int hashCode() {
	return 100;
}

public static void main(String[] args) {
	Pen p1 = new Pen(25.0);
	Pen p2 = new Pen(10.0);
	System.out.println(p1);
	System.out.println(p2);
	System.out.println(p2.equals(p1));
	System.out.println(p1.hashCode());
}
}

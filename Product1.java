package com.rc.objectclass;

public class Product1 {
int pId;
String pName;
int noOfP;
public Product1(int pId, String pName, int noOfP) {
//	super();
	this.pId = pId;
	this.pName = pName;
	this.noOfP = noOfP;
}
/*public String toString() {
	System.out.println(pId);
	System.out.println(pName);
	System.out.println(noOfP);
	return" ";
}*/
public boolean equals(Object o) {
	if(o instanceof Product1) {
		Product1 p1 = (Product1)o;
		return this.pId==pId && this.pName==pName && this.noOfP == noOfP;
	}
	return false;
}
public int hashCode() {
	return 1000;
}
public static void main(String[] args) {
	Product1 pa = new Product1(1,"Mobile",100);
	Product1 pb = new Product1(2,"Laptop",200);
	System.out.println(pa);
	System.out.println(pb);
	System.out.println(pa.equals(pb));
	System.out.println(pb.equals(pa));
	System.out.println(pa.hashCode());
	System.out.println(pb.hashCode());
	System.out.println();
}
}

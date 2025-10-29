package com.rc.objectclass;

public class Product {
int productId;
String productName;
int noOfProducts;

public Product(int productId, String productName, int noOfProducts) {
	this.productId = productId;
	this.productName = productName;
	this.noOfProducts = noOfProducts;
}
@Override
public String toString() {
	System.out.println(this.productId);
	System.out.println(this.productName);
	System.out.println(this.noOfProducts);
	return "";
}
@Override
public boolean equals(Object o)
{
if(o instanceof Product) {
	Product p = (Product)o;
	return this.productId==p.productId && this.productName==p.productName && this.noOfProducts == p.noOfProducts;
	}
return false;
}
@Override
public int hashCode() {
	return 100;
}

public static void main(String[] args) {
	Product p1 = new Product(1,"Laptop",30);
	Product p2  = new Product(1,"Laptop",30);
	System.out.println(p1);
	System.out.println(p2);
	System.out.println();
	System.out.println(p1.equals(p2));
	System.out.println(p2.equals(p1));
	System.out.println();
	System.out.println(p1.hashCode());
	System.out.println(p2.hashCode());
	
}
}

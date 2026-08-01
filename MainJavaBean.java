package com.jspider.questions;

class Creditcard{
	private long phno;
	private int pin;

public long getphno() {
	return phno;
}
public void setphno(long phno) {
	this.phno=phno;
}
public int getpin() {
	return pin;
}
public void setpin(int pin) {
	this.pin=pin;
}
void play() {
	System.out.println(getphno());
	System.out.println(getpin());
}
}

public class MainJavaBean {
	public static void main(String[] args) {
		Creditcard c1=new Creditcard();
		c1.setphno(3545758l);
		c1.setpin(2345);
		c1.play();
		
		Creditcard c2=new Creditcard();
		c2.setphno(35545645758l);
		c2.setpin(7777);
		c2.play();
	}
	
	

}

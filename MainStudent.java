// package com.jspider.questions;

class student{
	private String name;
	private int id;
	
	public String getname() {
		return name;
	}
	public void setname(String name) {
		this.name=name;
	}
	public int getid() {
		return id;
	}
	public void setid(int id) {
		this.id=id;
	}
	void play() {
		System.out.println(getname());
		System.out.println(getid());
		System.out.println("_________________________________________");
	}
}
public class MainStudent {
	 public static void main(String []args) {
		 student s1=new student();
		 s1.setname("prasath");
		 s1.setid(101);
		 s1.play();
		 
		 student s2=new student();
		 s2.setname("praveen");
		 s2.setid(102);
		 s2.play();
	 }
	 }
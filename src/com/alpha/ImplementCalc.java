package com.alpha;



public class ImplementCalc implements Calculator {
   @Override
   public void add(int a,int b) {
	      System.out.println("Addition of two numbers is:"+(a+b));
	   }
   @Override
   public void add(int a,int b,int c) {
	   System.out.println("Addition of three numbers is:"+(a+b+c));
   }
   @Override
   public void add(double a,double b,int c,int d) {
	    System.out.println("Addition of four numbers is:"+(a+b+c+d));
	   
   }
}

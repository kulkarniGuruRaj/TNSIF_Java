package org.tnsif.cg.c2tc.exceptionhandeling;

public class ThrowDemo {

	public static void main(String[] args) {
			int age =15;
			if (age<18) {
				throw new ArithmeticException("you are not elegible");
			}
			else {
				System.out.println("Yoou are elegible");
			}
		  
	}

}

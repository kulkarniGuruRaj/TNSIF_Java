package org.tnsif.cg.c2tc.lambdaexp;

interface Bonus2
{
	double calculate(double salary, double percentage); 
}

public class LamdaWithTwoPara {

	public static void main(String[] args) {
		// Parentheses are required when using 2 or more parameters
		Bonus2 bonus = (salary, percentage) -> salary+(salary * percentage) / 100;
		
		double result = bonus.calculate(40000, 10);
		System.out.println("Total Salary after bonus : " + result);
	}

}
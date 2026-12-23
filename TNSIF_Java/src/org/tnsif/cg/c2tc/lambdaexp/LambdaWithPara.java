package org.tnsif.cg.c2tc.lambdaexp;

@FunctionalInterface
interface Bonus1
{
	double calculate(double salary); 
}

public class LambdaWithPara {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 Bonus1 bonus=salary->salary*10/100;  //Lambda Expression  (argument-list) -> {body};  
 double result=bonus.calculate(40000);
 System.out.println("Bonus :"+result );
	}

}

package org.tnsif.cg.c2tc.exceptionhandeling;

public class FinallyDemo {

	public static void main(String[] args) {
		try {
			int value=10/0;
			
		}catch(Exception e)
		{
			System.out.println(e);
			
		}
		finally {
			System.out.println("The finally block is optional.It is executed whether or not exception occurs.");
		}
		
	}

}

package org.tnsif.cg.c2tc.exceptionhandeling;




public class TryMultippleCatchDemo {
	public static void main(String[] args) {
		int number[]=new int[4];
		try {
			
			
			 number[9]=50/0;
		}catch (ArithmeticException e){
			System.out.println("arry Index out of bond"+e.getMessage());
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("arry Index out of bond"+e.getMessage());
		}
			
				
			}
			
}


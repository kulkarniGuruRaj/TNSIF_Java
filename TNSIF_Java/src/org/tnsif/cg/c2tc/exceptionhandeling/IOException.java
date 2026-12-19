package org.tnsif.cg.c2tc.exceptionhandeling;
import java.io.BufferedReader;
import java.io.FileReader;

public class IOException {

	public static void main(String[] args) throws java.io.IOException 
	{
		try {
			BufferedReader br=new BufferedReader(new FileReader ("\\Resume\\New Text Document"));
			String data=" ";
			while((data=br.readLine())!=null)
			{
				System.out.println(data);
			}
		}catch(Exception e)
		{
			System.out.println(e);
		}
		

	}

}

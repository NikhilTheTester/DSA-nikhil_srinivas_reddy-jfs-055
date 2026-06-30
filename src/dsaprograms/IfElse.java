package dsaprograms;

import java.util.Scanner;

public class IfElse {
	public static void main (String [] args)
	{
	 Scanner sc = new Scanner(System.in);
	 System.out.println("enter username");
	 String username = sc.next();
	 System.out.println("enter pwb");
	 String pwb= sc.next();
	 
	 if(username.equals("nikhil") && pwb.equals("nikhil123"))
			 {
		      System.out.println("login sucess");
			 }
	 else
	 {
		  System.out.println("login denied");
	 }

}
}
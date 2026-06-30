package dsaprograms;
import java.util.Scanner;
public class Bank {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int bal = 5000;
		System.out.println("enter amount to withdraw");
		
		int withdraw= sc.nextInt();
		
		if (withdraw <= bal)
		{
			System.out.println(" with draw scuess:" + withdraw);
		}
		else
		{
			System.out.println("insufficient funds");
		}
	}

}

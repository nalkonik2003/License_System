package conditional_statement;

import java.util.Scanner;

public class License1 {
	
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your age:");
		int age=sc.nextInt();
		License l1=new License();
		l1.check(age);
		
	}

}

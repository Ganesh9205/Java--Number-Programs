package recursion;

import java.util.Scanner;

public class buzzNum {
	static Scanner userInput = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Enter the number to check: ");
		int number = userInput.nextInt();
		
		if(number%7==0 || number%10==7) {
			System.out.println(number+" is a Buzz number");
		}
		else {
			System.out.println(number+" is not a Buzz number");
		}
	}

}

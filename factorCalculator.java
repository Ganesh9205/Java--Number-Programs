package recursion;

import java.util.Scanner;

public class factorCalculator {

	static Scanner userInput = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Enter a number: ");
		int number = userInput.nextInt();
		int count = 0;
		
		System.out.println("The factors are: ");
		for(int i=1; i<=number; i++) {
			if(number%i==0) {
				count++;
			System.out.println(i);	
			}
		}
		if(count==2) {
			System.out.println(number+ " is also a prime number");
		}
	}

}

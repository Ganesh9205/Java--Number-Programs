package recursion;

import java.util.Scanner;

public class perfectSquare {
	static Scanner userInput=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Enter a number to check: ");
		int number = userInput.nextInt();
		boolean isperfectsquare = false;
		int perfectsquare = 0;
		
		for(int i=1; i<=number/2; i++) {
			int product = i*i;
			if(number==product) {
				isperfectsquare = true;
				perfectsquare = i;
				break;
			}
		}
		if(isperfectsquare) {
			System.out.println("Perfect Square of" +number+ "is"+ perfectsquare);
		}
		else {
			System.out.println("No perfect square for "+number);
		}

	}

}

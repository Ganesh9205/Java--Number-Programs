package recursion;

import java.util.Scanner;

public class primeNumber {
	static Scanner userInput = new Scanner(System.in);
	public static void main(String[] args) {
	 int Originalnumber = getnumber();
	 checkPrime(Originalnumber);
	}

	public static int getnumber() {
		System.out.println("Enter a number to check: ");
		int number = userInput.nextInt();
		return number;
	}

	public static void checkPrime(int number) {
		boolean isPrime = true;
		if(number==1) {
			System.out.println("1 is neither prime nor composite");
		}
		else {
		if(number>0){
			for(int i = 2;i<number;i++) {
				if(number%i==0) {
					isPrime = false;
				}
			}
			if(isPrime) {
				System.out.println(number+ " is a prime number");
			}
			else {
				System.out.println(number+ " is not a prime number");
			}
		}
		else {
			System.out.println(number+ " is not a prime number");
		}
	}
	}
	
}


package recursion;

import java.util.Scanner;

public class FibonacciSeries {
	static Scanner userInput = new Scanner(System.in);
	public static void main(String[] args) {
		generateFibonacci(getNumber());

	}
	
	public static int getNumber() {
		System.out.println("Enter no. of Fibonacci numbers you want: ");
		int number = userInput.nextInt();
		return number;
	}
	
	public static void generateFibonacci(int number) {
		int a = 0;
		int b = 1;
		
		System.out.println(a);
		System.out.println(b);
		int sum = 0;
		for(int i = 3; i<=number; i++) {
			sum = a+b;
			System.out.println(sum);
			a=b;
			b=sum;
		}
	}
	
}

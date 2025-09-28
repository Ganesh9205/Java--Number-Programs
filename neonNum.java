package recursion;

import java.util.Scanner;

public class neonNum {
	static Scanner userInput = new Scanner(System.in);
	public static void main(String[] args) {
		int originalnumber=userInput();
		int square=squareInput(originalnumber);
        int result=sumofalldigits(square);
        isneonnum(originalnumber,result);
	}
	public static int userInput() {
		System.out.print("Enter a number:");
		int number=userInput.nextInt();
		userInput.nextLine();
		return number;
	}
	public static int squareInput(int number) {
		return number*number;
	}
	 public static int sumofalldigits(int number) {
		 int sum=0;
		 while(number>0) {
		 sum+=number%10;
		 number/=10;}
	     return sum;
	 }
	 public static void isneonnum(int number,int result) {
			if(number == result) {
				System.out.println(number+" is a neon number");
			}
			else {
				System.out.println(number+" is not a neon number");
			}
			
		}

}

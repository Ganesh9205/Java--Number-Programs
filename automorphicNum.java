package recursion;
import java.util.Scanner;


public class automorphicNum {
	static Scanner userInput = new Scanner(System.in);
	public static void main(String[] args) {
		int Originalnumber=userInput();
		int square = squareInput(Originalnumber);
        int splitfactor = splitfactor(Originalnumber);
        int endsplit =getendsplit(square,splitfactor);
		isautomorphic(Originalnumber, endsplit);
	}

	//take user input
	public static int userInput() {
		System.out.println("Enter the number to check: ");
		int number = userInput.nextInt();
		userInput.nextLine();
		return number;
	}
	
	//square the input
	public static int squareInput(int number) {
		return number*number;
		
	}
	
	//count of digits
	public static int splitfactor(int number) {
		int temp = number;
		int count = 0;
		while(temp>0) {
			temp/=10;
			count++;
		}
	   int base=10;
	   int splitfactor=1;
	   for(int i=0;i<count;i++) {
		  splitfactor*=base; 
	   }
		return splitfactor;
	}
	public static int getendsplit(int number,int splitfactor) {
		return number%splitfactor;
	}
	public static void isautomorphic(int number,int endsplit) {
		if(number == endsplit) {
			System.out.println(number+" is an automorphic number");
		}
		else {
			System.out.println(number+" is not an automorphic number");
		}
		
	}
}

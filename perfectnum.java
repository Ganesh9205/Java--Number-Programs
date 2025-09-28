package recursion;
import java.util.Scanner;
public class perfectnum {
static Scanner userInput=new Scanner(System.in);
	public static void main(String[] args) {
		//get user input
		System.out.print("Enter a number to check: ");
		int Number = userInput.nextInt();
		
		//check if it is positive
		if(Number<=0) {
			System.out.println(Number+ " is not a Perfect number");
		}
		else {
			int temp = Number;
			int sum = 0;
			//find factors by dividing from 1 to one digit less than number
			for(int i=1;i<temp;i++) {
				//if perfect/proper factor, add it to sum
				if(temp%i==0) {
					sum += i;
				}
			}
			//compare sum with Number
			if(sum==Number) {
				System.out.println(Number+ " is a Perfect number");
			}else {
				System.out.println(Number+ " is not a Perfect number");
			}
		}

	}

}


//Note: We can also take i = 2 as any number can be divisible by 1. 
//In this case, inital value of sum should also be 1
package recursion;
import java.util.Scanner;
public class armstrong {
	
		static Scanner userInput = new Scanner(System.in);
		public static void main(String[] args) {
			//accept number
			System.out.println("Enter a number to check: ");
			int originalNum = userInput.nextInt();
			
			int temp = originalNum;
			
			//count 
			int count = 0;
			while(temp>0) {
				temp/=10;
				count++;
			}
			//armstrong main logic
			temp = originalNum;
			int sum = 0;
			
			while(temp>0) {
				int base = temp%10;
				int num = 1;
				for(int i = 1; i<=count; i++) {
					num *= base;
				}
				
				sum += num;
				temp /=10;
			}
			System.out.println(sum);
			 if(sum == originalNum) {
				 System.out.println(originalNum+" is an Armstrong number");
			 }
			 else {
				 System.out.println(originalNum+" is not an Armstrong number");
			 }

		}

	}

	



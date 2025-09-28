package recursion;
import java.util.*;


public class duckNumber {

	static Scanner userInput = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Enter a number to check: ");
		String number = userInput.next();
		
		//store the number as a string
		String originalnumber = number;
		
		//store first digit seperately
		char firstDigit = originalnumber.charAt(0);
		boolean isDuck = false;
		
		if(firstDigit == '0') {
			System.out.println(number+" is a Duck Number");
		}
		else {
			//run a loop for checking remaining digits
			for(int i = 1; i<originalnumber.length();i++) {
				if(originalnumber.charAt(i) == '0') {
					isDuck = true;
				}
			}
		if(isDuck == true) {
			System.out.println(number+" is a Duck Number");
		}
		else {
			System.out.println(number+" is not a Duck Number");
		}
		}

	}

}

/*Observation: if normal dms is applied to print if num is Duck or not, it repeatedly prints the 
 * statements due to loop. So took a boolean variable for the same*/
 
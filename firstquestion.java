import java.util.Scanner;

public class firstquestion {

	public static void main(String[] args) {

		        Scanner scanner = new Scanner(System.in);

		        System.out.print("Enter the number of integers: ");

		        int n = scanner.nextInt();

		        int[] numbers = new int[n];

		        System.out.println("Enter " + n + " integers:");

		        for (int i = 0; i < n; i++) {

		            numbers[i] = scanner.nextInt();

		        }

		        int evenSum = 0;

		        int oddSum = 0;

		        for (int i = 0; i < n; i++) {

		            if (numbers[i] % 2 == 0) {

		                evenSum += numbers[i]; 

		            } else {

		                oddSum += numbers[i];  

		            }

		        }



		        System.out.println("Sum of even numbers: " + evenSum);

		        System.out.println("Sum of odd numbers: " + oddSum);

		    }

		





	}

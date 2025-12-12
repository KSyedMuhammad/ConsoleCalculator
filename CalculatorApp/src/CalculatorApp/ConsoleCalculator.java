package CalculatorApp;

import java.util.Scanner;

public class ConsoleCalculator {
	
	public static void main(String [] args) {
		
		Scanner sc = new Scanner(System.in);
		Calculation calc = new Calculation();
		int choice;
		
		while(true) {
			System.out.println("\n===== Calculator Menu =====");
			System.out.println("1. Add");
			System.out.println("2. Subtract");
			System.out.println("3. Multiply");
			System.out.println("4. Divide");
			System.out.println("5. Square Root");
			System.out.println("6. Power");
			System.out.println("7. Exit");
			System.out.println("Enter Your Choice: ");
			choice = sc.nextInt();
			
			
		}
	}
}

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
			
			try {
				switch(choice) {
				
				case 1: 
					System.out.println("Enter two numbers: ");
					System.out.println("Result = " +calc.add(sc.nextDouble(), sc.nextDouble()));
					break;
				
				case 2:
					System.out.println("Enter two numbers: ");
					System.out.println("Result = " +calc.subtract(sc.nextDouble(), sc.nextDouble()));
					break;
				
				case 3:
					System.out.println("Enter two numbers: ");
					System.out.println("Result = " +calc.divide(sc.nextDouble(), sc.nextDouble()));
					break;
					
				case 4:
					System.out.println("Enter two numbers: ");
					System.out.println("Result = " +calc.multiply(sc.nextDouble(), sc.nextDouble()));
					break;
						
				case 5:
					System.out.println("Enter numbers: ");
					System.out.println("Result = " +calc.squareRoot(sc.nextDouble()));
					break;
				
				case 6: 
					System.out.println("Enter two numbers: ");
					System.out.println("Result = "+calc.power(sc.nextDouble(), sc.nextDouble()));
					break;
				case 7: 
					System.out.println("Exiting...");
					System.exit(0);
				default:
                    System.out.println("Invalid choice!");		
					
				}
				
			}catch(Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}
}

package example;

import java.util.Scanner;

public class calculator {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		char choice;
		boolean flag=true;
		
		do {
			//getting the numbers
			System.out.print("Enter a number 1: ");
			double num1=sc.nextDouble();
			System.out.print	("Enter a number 2: ");
			double num2=sc.nextDouble();
			System.out.println();
			
			// choosing the operator
			System.out.println("OPTIONS");
			System.out.println();
			System.out.println("1.ADDITION\n2.SUBTRACTION\n3.MULTIPLCATION\n4.DIVIDE\n5.EXIT");
			System.out.print("\t\t\tchoose the option : ");
			int operator=sc.nextInt();
		
			
			switch (operator) {
			
			case 1:  System.out.println("\t\t\tAdded : "+(num1+num2));
						break;
			case 2: System.out.println("\t\t\tSubtracted : "+(num1-num2)); 
						break;
			case 3:  System.out.println("\t\t\tMultiplied : "+num1*num2); 
						break;
			case 4: if(num2==0) {
				
				System.out.println("cannot divide a number by zero");
			}else {
				System.out.println("\t\t\tdivided : "+num1/num2);
			}
				break;
			case 5: System.out.print("\t\t\tdo you want to exit (y/n) : ");
			choice=sc.next().charAt(0);
			if(choice=='y' || choice=='Y') {
				flag=false;
				System.out.println("\t\t\tcalculator closed");
			}
			else
				flag=true;
			break;
			 
			default:System.out.println("\t\t\tInvalid operator"); 		
			
		}
			
			
		}while(flag);
		
	}

}

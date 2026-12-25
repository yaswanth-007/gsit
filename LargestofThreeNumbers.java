package assignments;
import java.util.Scanner;
public class LargestofThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.print("Enter first number: ");
		int num1=scanner.nextInt();
		System.out.print("Enter second number: ");
		int num2=scanner.nextInt();
		System.out.print("Enter third number: ");
		int num3=scanner.nextInt();
		if((num1>=num2) && (num1>=num3)){
			System.out.println("Largest number: "+num1);
		}
		else if((num2>=num1) && (num2>=num3)){
			System.out.println("Largest number: "+num2);
		}
		else 
			System.out.println("Largest number: "+num3);
		
		

	}

}

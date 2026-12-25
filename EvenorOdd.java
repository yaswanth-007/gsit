package assignments;
import java.util.Scanner;
public class EvenorOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num=scanner.nextInt();
		if(num%2==0)
			System.out.println(num+" is an even number");
		else
			System.out.println(num+" is an odd number");
			

	}

}

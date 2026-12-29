package assignments;

public class CalculatorUsingSwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char operator='%';
		int num1=12;
		int num2=4;
		switch(operator) {
		case '+':System.out.println(num1+num2);break;
		case '-':System.out.println(num1-num2);break;
		case '*':System.out.println(num1*num2);break;
		case '/':System.out.println((num1*0.1)/num2);break;
		case '%':System.out.println(num1%num2);break;
		}

	}

}

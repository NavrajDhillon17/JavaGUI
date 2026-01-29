import java.util.Scanner;
class bank{
	void withdraw(double amount,double bal) {
		try {
			if(amount>bal) {
				throw new ArithmeticException("Insufficient");
			}
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Transaction complete");
		}
	}
}
public class trycatch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double a=sc.nextDouble();
		double b=sc.nextDouble();
		bank bb=new bank();
		bb.withdraw(a, b);
		

	}

}

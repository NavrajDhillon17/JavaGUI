import java.util.Scanner;


public class method {
	public static boolean prime(int a) {
		if(a<2) {
			return false; 
		}
		for(int i=2;i*i<=a;i++) {
			if(a%i==0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		
		System.out.println(prime(a));
		

	}

}

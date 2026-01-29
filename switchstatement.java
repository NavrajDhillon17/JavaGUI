import java.util.Scanner;
public class switchstatement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		switch(a) {
		case 1:
			System.out.println("mon");
			break;
		case 2:
			System.out.println("tues");
			break;
		case 3:
			System.out.println("wednes");
			break;
		case 4:
			System.out.println("thurs");
			break;
		default:
			System.out.println("invalid");
		}
		sc.close();

	}

}

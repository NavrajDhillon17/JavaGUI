import java.util.Scanner;
enum pizza{
	LARGE,MEDIUM,SMALL
}
public class Enumg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try {
			pizza size=pizza.valueOf(sc.nextLine().toUpperCase());
			System.out.println(size);
		}
		catch(IllegalArgumentException e) {
			System.out.println("Invalid");
		}
		

	}

}

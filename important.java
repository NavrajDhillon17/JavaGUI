import java.io.*;
import java.util.Scanner;
public class important {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			int v=sc.nextInt();
			System.out.println(v);
		}
		catch(Exception e) {
			System.out.println("invalid");
		}
	}

}
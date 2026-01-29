import java.util.Scanner;
import java.io.*;

public class reverse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String aa=sc.nextLine();
		int mid=aa.length()/2;
		String f=aa.substring(0,mid);
		String s=aa.substring(mid);

		StringBuilder a=new StringBuilder(s);
		a.reverse();
		System.out.println("first: "+f+"second: "+a.toString());
		// TODO Auto-generated method stub

	}

}

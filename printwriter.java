import java.io.*;
import java.util.Scanner;
public class printwriter {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String name=sc.nextLine();
		int roll=sc.nextInt();
		double mark=sc.nextDouble();
		PrintWriter write=new PrintWriter(System.out,true);
		write.printf("Name: %s\nAge: %d\nMarks: %.2f",name,roll,mark);// TODO Auto-generated method stub
		write.close();
	}

}

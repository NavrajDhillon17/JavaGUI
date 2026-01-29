import java.util.Scanner;
import java.io.*;
public class words {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int x=0,y=1;
		for(int i=0;i<a;i++) {
			int temp;
			if(i==0||i==1) {
				temp=1;
			}
			else {
			temp=x+y;
			x=y;
			y=temp;
			}
			StringBuilder word=new StringBuilder();
			for(int j=0;j<temp;j++) {
				word.append((char)('A'+j%26));
			}
			System.out.println(word.toString());
		}
		// TODO Auto-generated method stub

	}

}

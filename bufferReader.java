import java.io.*;
public class bufferReader {

	public static void main(String[] args) {
		try(BufferedReader reader=new BufferedReader(new InputStreamReader(System.in))){
			System.out.println("enter no.");
			int n=Integer.parseInt(reader.readLine());
			int tol=0;
			for(int i=0;i<n;i++) {
				System.out.println("enter marks "+i+" :");
				tol+=Integer.parseInt(reader.readLine());
			}
			System.out.println("total marks = "+tol);
			System.out.println("avg marks = "+(double)tol/n);
		}
		catch(IOException | NumberFormatException e) {
			System.out.println("invalid number");
		}
		// TODO Auto-generated method stub

	}

}

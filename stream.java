import java.io.*;
public class stream {
	public static void main(String[] arg) {
		try(FileInputStream input = new FileInputStream("input.txt");
				FileOutputStream output=new FileOutputStream("output.txt")){
			int data;
			while((data = input.read())!=-1) {
				output.write(data);
			}
			System.out.println("data copied");
		}
		catch(IOException e) {
			System.out.println("error: "+e.getMessage());
		}
		
	}

}

import java.util.Scanner;
public class ww {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		String checked="";
		for(int i=0;i<a.length();i++) {
			char current=a.charAt(i);
			if(current ==' ') {
				continue;
			}
			if(checked.indexOf(current)==-1) {
				int count=0;
				for(int j=0;j<a.length();j++) {
					if(a.charAt(j)==current) {
						count++;
					}
				}
				System.out.println("frequency: "+count+"->"+current);
				checked+=current;
				
			}

		}
		// TODO Auto-generated method stub

	}

}

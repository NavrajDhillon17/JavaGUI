
public class multicatch {

	public static void main(String[] args) {
		try {
			String str=null;
			System.out.println(str.length());
		}
		catch(NullPointerException | ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		// TODO Auto-generated method stub

	}

}

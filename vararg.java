import java.util.Scanner;
public class vararg {
	public static int sum(int... nums) {
		int t=0;
		for(int num:nums) {
			t+=num;
		}
		return t;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		String []inputarr=input.split(" ");
		int []nums=new int[inputarr.length];
		for(int i=0;i<inputarr.length;i++) {
			nums[i]=Integer.parseInt(inputarr[i]);
		}
		int r=sum(nums);
		System.out.println(r);
	}

}

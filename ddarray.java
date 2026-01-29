import java.util.Scanner;
public class ddarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		for(int i=n;i>=0;i--) {
			for(int j=n;j>=0;j--) {
				System.out.printf(arr[i][j]+" ");
			}
			System.out.println(" ");
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n/2;j++) {
				int temp=arr[i][j];
				arr[i][j]=arr[i][n-1-j];
				arr[i][n-1-j]=temp;
			}
		}
		for(int []row:arr) {
			for(int val:row) {
				System.out.printf(val+" ");
			}
			System.out.println(" ");
		}
		
	}

}

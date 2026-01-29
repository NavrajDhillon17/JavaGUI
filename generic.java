import java.util.*;
class aabb<T>{
	void set1(T a) {
		System.out.println(a);
	}
}
public class generic {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		aabb<Integer> obj=new aabb<>();
		obj.set1(a);
		// TODO Auto-generated method stub

	}

}

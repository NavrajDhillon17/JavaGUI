import java.util.Scanner;
class aa {
	String name;
	int id;
	double sal;
	aa(String name,int id,double sal){
		this.name=name;
		this.id=id;
		this.sal=sal;
	}
}

class manage extends aa{
	String dep;
	manage(String name,int id,double sal,String dep){
		super(name,id,sal);
		this.dep=dep;
	}
	void dis() {
		System.out.println(dep+name+id+sal);
	}
}
public class inheritence{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//		String a=sc.nextLine();
//		int b=sc.nextInt();
//		double c=sc.nextDouble();
//		String d=sc.nextLine();
		manage obj= new manage(sc.nextLine(),sc.nextInt(),sc.nextDouble(),sc.nextLine());
		obj.dis();

	}
}

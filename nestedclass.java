import java.util.Scanner;
class comp{
	
	static class emp{
		String name;
		int age;
		emp(String name,int age){
			this.name=name;
			this.age=age;
		}
		void disp() {
			System.out.println("employ name: "+name);
			System.out.println("employ age: "+age);
		}
		
	}
}
public class nestedclass {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		String name=sc.nextLine();
		int age=sc.nextInt();
		
		comp.emp obj=new comp.emp(name,age);
		obj.disp();
		sc.close();

		// TODO Auto-generated method stub

	}
	

}

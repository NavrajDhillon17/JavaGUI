// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String a=sc.nextLine();
        StringBuilder aa=new StringBuilder();
        boolean []seen=new boolean[222];
        for(int i=0;i<a.length();i++){
            char b=a.charAt(i);
            if(!seen[b]){
                aa.append(b);
                seen[b]=true;
            }
        }
        System.out.println(aa.toString());
    }
}

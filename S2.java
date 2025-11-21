import java.util.*;
public class S2 {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		String x=sc.nextLine();
		StringBuffer sb=new StringBuffer(x);
		sb.insert(sb.length(),"A");
		System.out.println(sb+"");
		for(int i=0;i<sb.length();i++){
			sb.delete(i,i+1);
			System.out.println(sb+"");
		}
		sb.reverse();
		System.out.println(sb+"");
	}
}
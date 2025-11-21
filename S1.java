import java.util.*;
public class S1 {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		String x=sc.nextLine();
		StringBuffer sb=new StringBuffer(x);
		sb.append("A");
		System.out.println(sb+"");
		sb.insert(2,"X");
		System.out.println(sb+"");
		sb.insert(0,"X");
		System.out.println(sb+"");
		sb.reverse();
		System.out.println(sb+"");
	}
}
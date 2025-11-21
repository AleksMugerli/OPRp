import java.util.*;
public class S3 {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		String x=sc.nextLine();
		String x1;
		StringBuffer sb=new StringBuffer(x);
		sb.reverse();
		System.out.println(sb+"");
		x1=sb.toString();
		if(x1.equals(x))
			System.out.println(sb+" je palindrom.");
		else
			System.out.println(x+" ni palindrom");
	}
}
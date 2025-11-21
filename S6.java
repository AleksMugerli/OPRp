import java.util.*;

public class S6 {
	
    public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in); 
		String x=sc.nextLine();
		String x1;
		StringBuffer sb=new StringBuffer(x);
		int d=sb.length()-1,i1=0;
		char c1=sb.charAt(0),c='a';
		
		for(int i=0;i<sb.length();i++){
			if(sb.charAt(i)==' '){
				c=sb.charAt(i-1);
				sb.delete(i-1,i);
				sb.insert(i-1,c1);
				sb.delete(i1,i1+1);
				sb.insert(i1,c);
				System.out.println(sb+"");
				c1=sb.charAt(i+1);
				i1=i+1;
			}
		}
		if(Character.isLetterOrDigit(sb.charAt(d))){
				c=sb.charAt(d);
				sb.delete(d,d+1);
				sb.insert(d,c1);
				sb.delete(i1,i1+1);
				sb.insert(i1,c);
		}
		else{
				c=sb.charAt(d-1);
				sb.delete(d-1,d);
				sb.insert(d-1,c1);
				sb.delete(i1,i1+1);
				sb.insert(i1,c);
		}
		System.out.println(sb+"");
	}
}
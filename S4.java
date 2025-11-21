import java.util.*;

public class S4 {
	
    public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in); 
		String x=sc.nextLine();
		String x1;
		//char c='a';
		StringBuffer sb=new StringBuffer(x);
		int d=sb.length()-1;
		
		if(Character.isLetterOrDigit(sb.charAt(d))){
			sb.delete(d,d+1);
			sb.insert(d,"X");
		}
		else{
			sb.delete(d-1,d);
			sb.insert(d-1,"X");
		}
		for(int i=0;i<sb.length();i++){
			if(sb.charAt(i)==' '){
			sb.delete(i-1,i);
			sb.insert(i-1,"X");
			System.out.println(sb+"");
			}
		}
		System.out.println(sb+"");
	}
}
import java.util.*;

public class S7 {
	
    public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in); 
		String x=sc.nextLine();
		String x1="";
		char c1='a',c='a';
		int d=0;
		String[] tab=x.split(" ");
		for(int i=0;i<tab.length;i++){
			StringBuffer sb=new StringBuffer(tab[i]);
			c1=sb.charAt(0);
			d=sb.length()-1;
			c=sb.charAt(d);
			sb.delete(0,1);
			sb.insert(0,c);
			sb.delete(d,d+1);
			sb.insert(d,c1);
			x1+=sb+" ";
		}
		System.out.println(x1);
	}
}
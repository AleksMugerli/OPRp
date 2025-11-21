import java.util.*;

public class S9 {
	
    public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in); 
		String x=sc.nextLine();
		String x1="";
		char c1='a';
		int d=0;
		String[] tab=x.split(" ");
		for(int i=0;i<tab.length;i++){
			StringBuffer sb=new StringBuffer(tab[i]);
			d=sb.length()-1;
			c1=sb.charAt(d);
			sb.insert(0,c1);
			tab[i]=sb.toString();
			x1+=tab[i]+" ";
			
		}
		System.out.println(x1);
	}
}
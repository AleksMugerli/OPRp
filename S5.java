import java.util.*;

public class S5 {
	
    public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in); 
		String x=sc.nextLine();
		String x1="";
		//char c='a';
		String[] tab=x.split(" ");
		for(int i=0;i<tab.length;i++){
			StringBuffer sb=new StringBuffer(tab[i]);
			sb.delete(0,1);
			sb.insert(0,"X");
			x1+=sb+" ";
		}
		System.out.println(x1);
	}
}
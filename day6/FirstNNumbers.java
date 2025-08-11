import java.util.*;
public class FirstNNumbers
{
    static int Numbers(int n){
        if(n<1) return 0;
        System.out.print(n+" ");
        return Numbers(--n);
    }
	public static void main(String[] args) {
	    Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		Numbers(n);
	}
}

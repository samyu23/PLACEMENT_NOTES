import java.util.*;
public class SumFirstNNumbers
{
    static int Numbers(int n){
        if(n==1) return 1;
        else{
        return n + Numbers(n-1);
        }
    }
	public static void main(String[] args) {
	    Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		System.out.print(Numbers(n));
	}
}

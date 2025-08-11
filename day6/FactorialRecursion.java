import java.util.*;
public class FactorialRecursion
{
    static int FactorialRecursion(int n){
        if(n==1) return 1;
        else{
        return n * FactorialRecursion(n-1);
        }
    }
	public static void main(String[] args) {
	    Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		System.out.print(FactorialRecursion(n));
	}
}
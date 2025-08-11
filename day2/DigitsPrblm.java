import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner s=new Scanner(System.in);
      int num=s.nextInt();
      int edigit=0,odigit=0,sum=0,osum=0,esum=0;
      while(num!=0){
        sum+=num%10;
        
        if((num%10)%2==0){
          edigit++;
          esum+=num%10;
        }
        else{
          odigit++;
          osum+=num%10;
        }
        num/=10;
      }
      System.out.print("Even digit: "+edigit+"\nOdd Digit: "+odigit);
      System.out.print("\nEven Sum: "+esum+"\nOdd Sum: "+osum);
      System.out.println("\nSum of digits: "+sum);
      
  }
}
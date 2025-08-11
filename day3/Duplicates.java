import java.util.*;
public class Transpose {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();        
	System.out.println("Duplicates");
        int[] dup=new int[n];
        int cnt=0;
        for(int i=0;i<n;i++){
          dup[i]=s.nextInt();
        }
        int duplicate=0;
        for(int i=0;i<dup.length;i++){
          cnt=1;duplicate=0;
          for(int j=i+1;j<dup.length;j++){
            if(dup[i]==dup[j] && dup[j]!=0){
              duplicate=dup[j];
              dup[j]=0;
              cnt++;
            } 
          }
          if(cnt>1) System.out.print(duplicate+":"+cnt+" ");
        }
    }
}
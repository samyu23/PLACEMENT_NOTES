
import java.util.*;
public class Main {
    public static void main(String[] args) {
                  Grp obj=new Grp(3);
                  obj.insert(0,1);
                  obj.insert(1,2);
                  obj.insert(0,2);
                  obj.display();
  }
}

class Grp{
  ArrayList<ArrayList<Integer>> list=new ArrayList<>();
  public Grp(int row){
    for(int i=0;i<row;i++)
    list.add(new ArrayList<>());
  }
  
  void insert(int u,int v){
    list.get(u).add(v);
    list.get(v).add(u);
  }
  void display(){
    for(int i=0;i<list.size();i++){
      System.out.println("ROW :"+i+" HAS");
      for(int j:list.get(i)){
        System.out.print(j+" ");
      }
      System.out.println();
    }
  }
}
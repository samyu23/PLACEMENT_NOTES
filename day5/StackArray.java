public class Main{
    int top=-1;
    int[] arr=new int[5];
    int length=arr.length;
    void push(int data){
        if(top==length-1) System.out.println("STACK IS FULL");
        else arr[++top]=data;
    }
    void peek(){
        if(top==-1) System.out.println("STACK IS EMPTY");
        else System.out.println(arr[top]);
    }
    void pop(){
        if(top==-1) System.out.println("STACK IS EMPTY");
        else{
            System.out.println(arr[top--]);
        }
    }
    void display(){
        if(top==-1) System.out.println("STACK IS EMPTY");
        else{
            for(int i=top;i>=0;i--){
                System.out.print(arr[i]+" ");
            }
        }
    }
	public static void main(String[] args) {
	    Main obj=new Main();
	    obj.push(10);
	    obj.push(20);
	    obj.push(30);
	    obj.push(3);
	    obj.display();
	    System.out.println();
	    System.out.println("Peek");
	    obj.peek();
	    obj.display();
	    System.out.println();
	    System.out.println("POP");
	    obj.pop();
	    obj.display();
	}
}

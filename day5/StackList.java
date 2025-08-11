
class Node{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
    } 
}

public class StackList{
    Node top=null;
    void push(int data){
        Node n=new Node(data);
        if(top==null) top=n;
        else{
            n.next=top;
            top=n;
        }
    }
    void peek(){
        if(top==null) System.out.println("STACK IS EMPTY");
        else System.out.println(top.data);
    }
    void pop(){
        if(top==null) System.out.println("STACK IS EMPTY");
        else{
            System.out.println(top.data);
            top=top.next;
        }
    }
    void display(){
        if(top==null) System.out.println("STACK IS EMPTY");
        else{
            Node temp=top;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
    }
	public static void main(String[] args) {
	    StackList obj=new StackList();
	    obj.push(10);
	    obj.push(20);
	    obj.push(30);
	    obj.push(3);
	    obj.display();
	    System.out.println();
	    System.out.println("Peek");
	    obj.peek();
	    System.out.println();
	    System.out.println("POP");
	    obj.pop();
	    obj.display();
	}
}

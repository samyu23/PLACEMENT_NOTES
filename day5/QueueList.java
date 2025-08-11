class Node{
    int data;
    Node next;
     public Node(int data){
         this.data=data;
         
     }
}

public class QueueList{
    Node front,rear;
    void enQueue(int data){
        Node n=new Node(data);
        if(front==null){
            front=n;
            rear=n;
        }
        else{
            rear.next=n;
            rear=n;
        }
    }
    void deQueue(){
        if(front==null) System.out.println("Queue IS EMPTY");
        else{
            System.out.print(front.data+" ");
            front=front.next;
        }
    }    
    void display(){
        if(front==null) System.out.println("Queue IS EMPTY");
        else{
            Node temp=front;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
    }
	public static void main(String[] args) {
	    QueueList obj1=new QueueList();
	    obj1.enQueue(10);
	    obj1.enQueue(20);
	    obj1.enQueue(30);
	    obj1.display();
	    obj1.deQueue();
	    obj1.enQueue(3);
	    obj1.display();
	   
	}
}

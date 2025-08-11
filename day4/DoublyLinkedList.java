class Node{
        int data;
        Node prev,next;
        Node(int data){
            this.data=data;
        }
}
class Operations{
        Node head,tail;
        void insert(int data){
            Node n=new Node(data);
            if(head==null){
                head=n;
                tail=n;
            }
            else{
                n.prev=tail;
                tail.next=n;
                tail=n;
            }
        }
        
        void insetAtStart(int data){
            Node n=new Node(data);
            head.prev=n;
            n.next=head;
            head=n;
        }
        
        void insertAtPos(int data,int pos){
            Node n=new Node(data);
            if(head==null) System.out.println("Invalid");
            else{
                Node temp=head;
                int i=1;
                while(i<pos-1 && temp.next!=null){
                    temp=temp.next;
                    i++;
                }
                n.next=temp.next;
                temp.next=n;
                n.prev=temp;
                n.next.prev=n;
            }
        }
            
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.next;
            }
        }
}



public class Main
{
	public static void main(String[] args) {
		Operations o=new Operations();
		o.insert(10);
		o.insert(30);
		o.insert(40);
		o.insetAtStart(5);
		o.insertAtPos(20,2);
		o.display();
	}
}
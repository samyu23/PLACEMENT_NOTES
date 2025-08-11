class Node{
        int data;
        Node next;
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
                tail.next=n;
                tail=n;
            }
        }
        
        void insetAtStart(int data){
            Node n=new Node(data);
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
		o.insert(20);
		o.insert(30);
		o.insetAtStart(4);
		o.insertAtPos(35,3);
		o.display();
	}
}
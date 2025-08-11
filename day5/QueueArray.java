public class QueueArray{
    int front=-1,rear=-1;
    int[] arr=new int[5];
    int length=arr.length;
    void enQueue(int data){
        if(rear==length-1) System.out.println("QUEUE IS FULL");
        else if(front==-1){
            arr[++front]=data;
            rear=front;
        }
        else{
            arr[++rear]=data;
        }
    }
    // void peek(){
    //     if(top==-1) System.out.println("STACK IS EMPTY");
    //     else System.out.println(arr[top]);
    // }
    void deQueue(){
        if(front==-1) System.out.println("QUEUE IS EMPTY");
        else{
            System.out.println(arr[front]);
            front++;
        }
    }
    void display(){
        if(front==-1) System.out.println("QUEUE IS EMPTY");
        else{
            for(int i=front;i<=rear;i++){
                System.out.print(arr[i]+" ");
            } 
        }
    }
	public static void main(String[] args) {
	    QueueArray obj1=new QueueArray();
	    obj1.enQueue(40);
	    obj1.enQueue(100);
	    obj1.enQueue(3);
	    obj1.enQueue(12);
	    obj1.deQueue();
	    obj1.display();
	   
	}
}


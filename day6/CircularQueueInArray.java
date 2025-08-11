class CircularQueueInArray{
        int n;
        int[] arr;
        int front,rear,size;
        public CircularQueueInArray(){
            n=10;
            arr=new int[n];
            size=0;
            rear=0;front=0;
        }
        public void enQueue(int data){
            if((rear+1)%n==front){
                System.out.println("QUEUE IS FULL");
                return;
            }
            arr[rear]=data;
            rear=(rear+1)%n;
            size++;
        }
        public void display(){
            for(int i=0;i<rear;i++){
                System.out.print(arr[i]+" ");
            }
        }
        public static void main(String[] args){
            CircularQueueInArray queue=new CircularQueueInArray();
            queue.enQueue(1);
            queue.enQueue(7);
            queue.enQueue(3);
            queue.enQueue(4);
            queue.enQueue(5);
            queue.display();
        }
    
}
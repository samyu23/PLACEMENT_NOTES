class PriorityQueue{
        int n;
        int[] arr;
        int items;
        public PriorityQueue(){
            n=10;
            arr=new int[n];
            items=0;
        }
        public void insert(int data){
            int i=0;
            if(items==0){
                arr[0]=data;
                items++;
                return;
            }
            for(i=items-1;i>=0;i--){
                if(data>arr[i]) arr[i+1]=arr[i];
                else break;
            }
            arr[i+1]=data;
            items++;
        }
        public void display(){
            for(int i=0;i<items;i++){
                System.out.print(arr[i]+" ");
            }
        }
        public static void main(String[] args){
            PriorityQueue queue=new PriorityQueue();
            queue.insert(1);
            queue.insert(7);
            queue.insert(3);
            queue.insert(4);
            queue.insert(5);
            queue.display();
        }
    
}
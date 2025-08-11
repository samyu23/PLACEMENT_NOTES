class BNode{
    int data;
    BNode right;
    BNode left;
    public BNode(int data){
        this.data=data;
    }
        
}

public class BinTree
{
    BNode root;
    public void root(int data){
        BNode n=new BNode(data);
        root=n;
    }
    public void insertAtLeft(BNode root,int data){
        BNode n=new BNode(data);
        root.left=n;
    }
    public void insertAtRight(BNode root,int data){
        BNode n=new BNode(data);
        root.right=n;
    }
    public void inOrderTraversal(BNode root){
        if(root==null) return;
        inOrderTraversal(root.left);
        System.out.println(root.data);
        inOrderTraversal(root.right);
    }
    public void preOrderTraversal(BNode root){
        if(root==null) return;
        System.out.println(root.data);
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }
    public void postOrderTraversal(BNode root){
        if(root==null) return;
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.println(root.data);
    }
	public static void main(String[] args) {
	    BinTree bn=new BinTree();
	    bn.root(10);
	    bn.insertAtLeft(bn.root,90);
	    bn.insertAtRight(bn.root,80);
	    bn.postOrderTraversal(bn.root);
	    
	    
	}
}

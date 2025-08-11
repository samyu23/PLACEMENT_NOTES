public class Main
{
    Bnode root;
    public void insert(int data){
        Bnode n=new Bnode(data);
        root=insertNode(root,n);
    }
    
    public Bnode insertNode(Bnode root,Bnode n){
        if(root==null){
            root=n;
        }
        else if(n.data<root.data){
            root.left=insertNode(root.left,n);
        }
        else if(n.data>root.data){
            root.right=insertNode(root.right,n);
        }
        return root;
    }
    
    public void inOrderTraversal(Bnode root){
        if(root==null) return;
        inOrderTraversal(root.left);
        System.out.println(root.data);
        inOrderTraversal(root.right);
    }
    
    public void preOrderTraversal(Bnode root){
        if(root==null) return;
        System.out.println(root.data);
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }
    public void postOrderTraversal(Bnode root){
        if(root==null) return;
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.println(root.data);
    }


	public static void main(String[] args) {
		Main node=new Main();
		node.insert(20);
		node.insert(50);
		node.insert(10);
		node.insert(60);
		node.insert(0);
		node.insert(70);
		node.insert(12);
		node.inOrderTraversal(node.root);
		System.out.println();
		node.preOrderTraversal(node.root);
		System.out.println();
		node.postOrderTraversal(node.root);
	}
}
class Bnode{
    int data;
    Bnode left, right;
    Bnode(int data){
        this.data=data;
    }
    
}
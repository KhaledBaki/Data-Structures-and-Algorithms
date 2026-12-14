import java.util.ArrayDeque;
import java.util.Queue;

public abstract class BinaryTree<genericType extends Comparable<genericType>>{
    

    // Nested Class
    public class TreeNode<E>{

        private final E element;
        private TreeNode<E> leftSibling;
        private TreeNode<E> rightSibling;

        public TreeNode(E element){
            this.element = element;
            this.leftSibling = null;
            this.rightSibling = null;
        };
    }

    private TreeNode<genericType> root;
    private int size = 0;


    /**
     * Prints Out the In-Order Traversal of the binary tree
     */
    public void inOrderTraversal(TreeNode<genericType> root){

        // Base case
        if(root == null){
            return;
        }

        // Visit Left Sub-tree
        inOrderTraversal(root.leftSibling);

        // Visit Root
        System.out.print(root.element + " ");

        // Visit right Sub-tree
        inOrderTraversal(root.rightSibling);
    }

    /**
     * Prints Out the pre-Order Traversal of the binary tree
     */
    public void preOrderTraversal(TreeNode<genericType> root){

        // Base case
        if(root == null){
            return;
        }
        
        // Visit Root
        System.out.print(root.element + " ");
        
        // Visit Left Sub-tree
        preOrderTraversal(root.leftSibling);

        // Visit right Sub-tree
        preOrderTraversal(root.rightSibling);
    }

    /**
     * Prints Out the post-Order Traversal of the binary tree
     */
    public void postOrderTraversal(TreeNode<genericType> root){

        // Base case
        if(root == null){
            return;
        }

        // Visit Left Sub-tree
        postOrderTraversal(root.leftSibling);

        // Visit right Sub-tree
        postOrderTraversal(root.rightSibling);

        // Visit Root
        System.out.print(root.element + " ");
    }

    @SuppressWarnings("")
    public void breadthFirstTraversal(){

        // BFS Uses a Queue Implementation
        Queue<TreeNode<genericType>> queue = new ArrayDeque<>();
    
        if (root == null){
            return;
        }

        queue.add(root);

        while(!queue.isEmpty()){

            // Dequeue a node from the queue
            TreeNode<genericType> node = queue.poll();
            

            // print out the node element
            System.out.print(node.element + " ");

            // enqueue its kids
           if (node.leftSibling != null) {
            queue.add(node.leftSibling);
            }

            if (node.rightSibling != null) {
            queue.add(node.rightSibling);
            }
        }
    }

    public int getSize(){
        return this.size;
    }

    public int getHeight(TreeNode<genericType> root){
        if (root == null){
            return 0;
        }
        return Math.max(getHeight(root.leftSibling), getHeight(root.rightSibling)) + 1;
    }

    
    public boolean search(genericType element){

        TreeNode<genericType> current = root;

        while(current != null){

            if (element.compareTo(current.element) == 0){
                return true;
            }
            
            else if (element.compareTo(current.element) < 0) {
                current = current.leftSibling;
            }

            else {
                current = current.rightSibling;
            }
        }
        return false;
    }


    public void insert(genericType element){

        if (root == null){
            root = new TreeNode<>(element);
            size++;
            return;
        }

        TreeNode<genericType> current = root;

        while(true){

            if (element.compareTo(current.element) < 0) {
                if (current.leftSibling == null){
                    current.leftSibling = new TreeNode<>(element);
                    size++;
                    return;   
                }
            
                current = current.leftSibling;
            }
    
            else if (element.compareTo(current.element) > 0) {
                if (current.rightSibling == null){
                    current.rightSibling = new TreeNode<>(element);
                    size++;
                    return;
                }

                current = current.rightSibling;
            }

            // duplicate value
            else{
                return;
            }
        }
    }

    public TreeNode<genericType> getRoot() {
        return this.root;
    }
    
}

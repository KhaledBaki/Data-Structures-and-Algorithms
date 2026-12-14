public class Main {

    private static class IntegerTree extends BinaryTree<Integer> {
    }

    public static void main(String[] args) {
        IntegerTree tree = new IntegerTree();

        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            tree.insert(value);
        }

        System.out.print("In-order:    ");
        tree.inOrderTraversal(tree.getRoot());
        System.out.println();

        System.out.print("Pre-order:   ");
        tree.preOrderTraversal(tree.getRoot());
        System.out.println();

        System.out.print("Post-order:  ");
        tree.postOrderTraversal(tree.getRoot());
        System.out.println();

        System.out.print("BFS:         ");
        tree.breadthFirstTraversal();
        System.out.println();

        System.out.println("Size:        " + tree.getSize());
        System.out.println("Height:      " + tree.getHeight(tree.getRoot()));
    }
}
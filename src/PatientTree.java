import java.awt.*;

class PatientTree {
    public static class TreeNode {
        public Patient patient;
        public TreeNode left, right;

        public TreeNode(Patient pat) {
            patient = pat;
            left = null;
            right = null;
        }
    }

    public class Iterator {
        PatientTree tree;
        private Stack<TreeNode> nodeStack;
        private PatientTree.Iterator iterator;

        public Iterator() {
            iterator = tree.new Iterator();
            nodeStack = new Stack<TreeNode>(100);
        }

        public Patient next() {
            return iterator.next();
        }

        private void findLeftmost (TreeNode startingNode, Stack<TreeNode> stack) {
            TreeNode node = startingNode;
            while (node != null) {
                stack.Push(node);
                node = node.left;
            }
        }

        private TreeNode Next() {
            TreeNode returnNode = nodeStack.Pop();
            if (returnNode.right != null) {
                findLeftmost(returnNode.right, nodeStack);
            }
            return returnNode;
        }
    }

    public TreeNode root;

    public PatientTree() {
        root = null;
    }

    // Add the new node newNode to the tree rooted at root.
    // Returns resulting tree.
    private TreeNode addNode(TreeNode root, TreeNode newNode) {
        if (root == null) {
            return newNode;
        }
        else {
            if (newNode.patient.getIdentity().isLessThan(root.patient.getIdentity())) {
                root.left = addNode(root.left, newNode);
            }
            else {
                if (root.patient.getIdentity().isLessThan(newNode.patient.getIdentity())) {
                    root.right = addNode(root.right, newNode);
                }
            }
        }
        return root;
    }

    public TreeNode add(Patient pat) {
        root = addNode(root, new TreeNode(pat));
        return null;
    }

    public TreeNode deleteNode(TreeNode root, PatientIdentity id) {
        TreeNode temp = root;
        TreeNode prev = null;

        if (temp != null && temp.patient.getIdentity() == id) {
            root = temp.right;
            addNode(root, temp.left);
            return root;
        }

        while (temp != null && temp.patient.getIdentity() == id) {
            if (temp.patient.getIdentity().isLessThan(root.patient.getIdentity())) {
                root.left = deleteNode(root.left, id);
            }
            if (root.patient.getIdentity().isLessThan(temp.patient.getIdentity())) {
                root.right = deleteNode(root.right, id);
            }
        }

        if (temp == null) {
            return null;
        }

        prev.right = temp.right;
        return root;
    }

    public TreeNode delete(Patient pat){
        root = deleteNode(root, pat.getIdentity());
        return null;
    }

    public Patient find(TreeNode root, PatientIdentity id) {
        if (root == null) {
            return null;
        }
        else {
            if (id == root.patient.getIdentity()) {
                return root.patient;
            }
            else {
                if (id.isLessThan(root.patient.getIdentity())) {
                    return find(root, root.patient.getIdentity());
                }
                else {
                    if (root.patient.getIdentity().isLessThan(id)) {
                        return find(root, id);
                    }
                }
            }
        }
        return root.patient;
    }

    private void printTree( TreeNode rootNode ) {
        if (rootNode != null) {
            System.out.println(rootNode.left);
            System.out.println(rootNode.toString());
            System.out.println(rootNode.right);
        }
    }
}
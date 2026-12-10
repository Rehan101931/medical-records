import java.util.Date;
public class BinarySearchTree {
    private TreeNode root;

    public BinarySearchTree() {
        root = null;
    }

    private class TreeNode {
        public Patient patient;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(Patient pat) {
            patient = pat;
            left = null;
            right = null;
        }
    }

    public void add(Patient pat) {
        root = addNode(root, new TreeNode(pat));
    }

    private TreeNode addNode(TreeNode root, TreeNode newNode) {
        if (root == null) {
            return newNode;
        }
        PatientID rootID = root.patient.getIdentity();
        PatientID newID = newNode.patient.getIdentity();
        if (newID.isLessThan(rootID)) {
            root.left = addNode(root.left, newNode);
        } else if (rootID.isLessThan(newID)) {
            root.right = addNode(root.right, newNode);
        }
        return root;
    }

    public Patient find(PatientID id) {
        TreeNode node = findNode(root, id);
        if (node == null) {
            return null;
        }
        return node.patient;
    }

    private TreeNode findNode(TreeNode root, PatientID id) {
        if (root == null) {
            return null;
        }
        PatientID rootID = root.patient.getIdentity();
        if (id.match(rootID)) {
            return root;
        } else if (id.isLessThan(rootID)) {
            return findNode(root.left, id);
        } else {
            return findNode(root.right, id);
        }
    }

    public void printTree() {
        printTree(root);
    }

    private void printTree(TreeNode root) {
        if (root != null) {
            printTree(root.left);
            System.out.println(root.patient);
            printTree(root.right);
        }
    }
}

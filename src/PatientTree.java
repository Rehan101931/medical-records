import java.util.Date;
public class PatientTree {
    private BinarySearchTree tree;
    public PatientTree() {
        tree = new BinarySearchTree();
    }
    public void add(Patient pat) {
        tree.add(pat);
    }
    public Patient find(PatientID id) {
        return tree.find(id);
    }
    public void printTree() {
        tree.printTree();
    }
    public class Iterator {
        private BinarySearchTree.Iterator iter;
        public Iterator() {
            iter = tree.new Iterator();
        }
        public Patient next() {
            return iter.next();
        }
        public Patient peek() {
            return iter.peek();
        }
    }
}
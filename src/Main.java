
public class Main {
    public static void main(String[] args) {
        int[] sizes = {1139, 2223, 5939,7291,2838,1928,9928,1000};
        for (int size : sizes) {
            HashTable table1 = new HashTable(size, true);
            HashTable table2 = new HashTable(size, false);
            boolean result1 = table1.importContraindications("contraindications.csv");
            boolean result2 = table2.importContraindications("contraindications.csv");
            if (result1 && result2) {
                System.out.println("Table size: " + size);
                System.out.println("8 character collisions: " + table1.getCollisions());
                System.out.println("4 character collisions: " + table2.getCollisions());
                System.out.println();
            } else {
                System.out.println("Import failed for size: " + size);
            }
        }
    }
}
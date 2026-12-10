public class HashTable {
    private Contraindications[] table;
    private int collisions;
    private boolean useEightChars;

    public HashTable(int size) {
        table = new Contraindications[size];
        collisions = 0;
    }
    public HashTable(int size, boolean useEightChars) {
        table = new Contraindications[size];
        collisions = 0;
        this.useEightChars = useEightChars;
    }
    public long hashCode(String name) {
        int length = name.length();
        if (length == 0) {
            return 0;
        }
        int[] indices = {0, 1, length / 3, length / 2, length / 2 + 1, 2 * length / 3, length - 2, length - 1};
        long hash_code = 0;
        for (int i = 0; i < indices.length; i++) {
            int index = indices[i];
            if (index < 0) {
                index = 0;
            }
            if (index >= length) {
                index = length - 1;
            }
            byte by = (byte) name.charAt(index);
            hash_code |= ((long) by & 0xFFL) << (i * 8);
        }
        return hash_code;
    }
    public long hashCode2(String name) {
        int length = name.length();
        if (length == 0) {
            return 0;
        }
        int[] indices = {0, length / 3, 2 * length / 3, length - 1};
        long hash_code = 0;
        for (int i = 0; i < indices.length; i++) {
            int index = indices[i];
            byte by = (byte) name.charAt(index);
            hash_code |= ((long) by & 0xFFL) << (i * 8);
        }
        return hash_code;
    }
    private int getIndex(String name) {
        if (useEightChars) {
            return (int) Math.floorMod(hashCode(name), table.length);
        } else {
            return (int) Math.floorMod(hashCode2(name), table.length);
        }
    }
    public boolean add(Contraindications contr) {
        int index = getIndex(contr.getMedicineName());
        int startIndex = index;
        while (table[index] != null) {
            if (table[index].getMedicineName().equals(contr.getMedicineName())) {
                return false;
            }
            collisions++;
            index = (index + 1) % table.length;
            if (index == startIndex) {
                return false;
            }
        }
        table[index] = contr;
        return true;
    }
    public Contraindications find(String name) {
        int index = getIndex(name);
        int startIndex = index;
        while (table[index] != null) {
            if (table[index].getMedicineName().equals(name)) {
                return table[index];
            }
            index = (index + 1) % table.length;
            if (index == startIndex) {
                return null;
            }
        }
        return null;
    }
    public int getCollisions() {
        return collisions;
    }
    public void resetCollisions() {
        collisions = 0;
    }
    public boolean importContraindications(String filename) {
        ContraindicationsReader reader =
                new ContraindicationsReader(this);
        return reader.readFile(filename);
    }
}
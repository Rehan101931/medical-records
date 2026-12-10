import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import java.util.Scanner;

public class PatientList {
    private PatientTree tree;
    public PatientList() {
        tree = new PatientTree();
    }
    public boolean add(Patient pat) {
        if (pat == null) {
            return false;
        }
        tree.add(pat);
        return true;
    }
    public Patient find(PatientID id) {
        return tree.find(id);
    }
    public PatientList merge(PatientList list1, PatientList list2) {
        PatientList merged = new PatientList();
        PatientList.Iterator iter1 = list1.new Iterator();
        PatientList.Iterator iter2 = list2.new Iterator();
        while (iter1.peek() != null) {
            merged.add(iter1.NextIndex());
        }
        while (iter2.peek() != null) {
            merged.add(iter2.NextIndex());
        }
        return merged;
    }
    public PatientList mergeSort(PatientList list) {
        return list;
    }

        public class Iterator {
            private PatientTree.Iterator iter;
            public Iterator() {
                iter = tree.new Iterator();
            }
            public Patient NextIndex() {
                return iter.next();
            }
            public Patient peek() {
                return iter.peek();
            }
        }

        public boolean saveToFile(String filename) {
            File file = new File(filename);
            try (FileWriter writer = new FileWriter(file)) {
                Iterator iter = new Iterator();

                while (iter.peek() != null) {
                    Patient pat = iter.NextIndex();
                    writer.write(pat.toCSV() + "\n");
                }
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        }
        public boolean importFromFile(String filename) {
            PatientReader reader = new PatientReader(this);
            return reader.readFile(filename);
        }
        static Date makeDate(String dob) {
            if (!validDate(dob)) {
                return null;
            }
            String[] dates = dob.split("-");
            Scanner scanner = new Scanner(dates[0] + " " +
                    dates[1] + " " + dates[2]);
            int month;
            int day;
            int year;
            if (dates[0].length() == 4) {
                year = scanner.nextInt();
                month = scanner.nextInt();
                day = scanner.nextInt();
            } else {
                month = scanner.nextInt();
                day = scanner.nextInt();
                year = scanner.nextInt();
            }
            scanner.close();
            if (month < 1 || month > 12 ||
                    day < 1 || day > 31 || year < 1) {
                return null;
            }
            Date date = new Date(year - 1900, month - 1, day);

            if (date.getMonth() != month - 1 ||
                    date.getDate() != day ||
                    date.getYear() != year - 1900) {
                return null;
            }
            return date;
        }
        private static boolean validDate(String dob) {
            if (dob.length() != 10) {
                return false;
            }
            if (!((dob.charAt(2) == '-' && dob.charAt(5) == '-') ||
                    (dob.charAt(4) == '-' && dob.charAt(7) == '-'))) {
                return false;
            }
            int hyphens = 0;
            for (int i = 0; i < dob.length(); i++) {
                if (dob.charAt(i) == '-') {
                    hyphens++;
                } else if (dob.charAt(i) < '0' ||
                        dob.charAt(i) > '9') {
                    return false;
                }
            }
            return hyphens == 2;
        }
        public boolean importPrescriptions(String filename) {
            PrescriptionReader reader = new PrescriptionReader(this);
            return reader.readFile(filename);
        }
    }


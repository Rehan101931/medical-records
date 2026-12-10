public class PrescriptionList {
    private ListRecord head;
    private ListRecord current;
    public PrescriptionList() {
        head = null;
    }
    private class ListRecord {
        public Prescription data;
        public ListRecord next;
        public ListRecord(Prescription pr) {
            data = pr;
            next = null;
        }
    }
    public void add(Prescription pr) {
        ListRecord newRecord = new ListRecord(pr);
        if (head == null) {
            head = newRecord;
            return;
        }
        if (comesBefore(pr, head.data)) {
            newRecord.next = head;
            head = newRecord;
            return;
        }
        ListRecord pBefore = head;
        while (pBefore.next != null &&
                !comesBefore(pr, pBefore.next.data)) {
            pBefore = pBefore.next;
        }
        newRecord.next = pBefore.next;
        pBefore.next = newRecord;
    }
    private static boolean comesBefore(Prescription pr1, Prescription pr2) {
        return pr1.getDateIssued().compareTo(
                pr2.getDateIssued()) > 0;
    }
    public void inIt() {
        current = head;
    }
    public Prescription next() {
        if (current == null) {
            return null;
        }
        Prescription pr = current.data;
        current = current.next;
        return pr;
    }

}


import java.util.Scanner;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Patient {
    private PatientID identity = null;
    private PrescriptionList prescriptions;
    public Patient( PatientID id ) {
        identity=id;
        prescriptions = new PrescriptionList();
    }

    public PatientID getIdentity() {
        return identity;
    }
    public String toString() {
        return "identity: " + identity.toString();
    }
    public PrescriptionList getPrescriptionList() {
        return prescriptions;
    }
    public String toCSV() {
        Date dob = identity.getDateOfBirth();
        int month = dob.getMonth() + 1;
        int day = dob.getDate();
        int year = dob.getYear() + 1900;
        String date = "";
        if (month < 10) {
            date += "0";
        }
        date += month + "-";
        if (day < 10) {
            date += "0";
        }

        date += day + "-" + year;
        return identity.getName().FullName() + ", " + date + ", " + identity.getUUID();
    }
    private static int difference_in_days(Date date1, Date date2) {
        long difference = Math.abs(date2.getTime() - date1.getTime());
        return (int) TimeUnit.DAYS.convert(difference, TimeUnit.MILLISECONDS);
    }
    public PrescriptionList getContraindications(HashTable table) {
        PrescriptionList result = new PrescriptionList();
        Date today = new Date();
        prescriptions.inIt();
        Prescription pr = prescriptions.next();
        while (pr != null) {
            if (difference_in_days(pr.getDateIssued(), today) > 365) {
                break;
            }
            if (!pr.getDateIssued().after(today)) {
                Contraindications contr = table.find(
                        pr.getMedicineName().toLowerCase());
                if (contr != null) {
                    PrescriptionList list = contr.getContraindications();
                    list.inIt();
                    Prescription medicine = list.next();
                    while (medicine != null) {
                        if (!containsMedicine(result,
                                medicine.getMedicineName())) {
                            result.add(medicine);
                        }
                        medicine = list.next();
                    }
                }
            }
            pr = prescriptions.next();
        }
        return result;
    }
    public boolean isContraindicated(Prescription pr, HashTable table) {
        PrescriptionList list = getContraindications(table);
        return containsMedicine(list, pr.getMedicineName());
    }
    private boolean containsMedicine(PrescriptionList list, String medicineName) {
        list.inIt();
        Prescription pr = list.next();
        while (pr != null) {
            if (pr.getMedicineName().equalsIgnoreCase(medicineName)) {
                return true;
            }
            pr = list.next();
        }
        return false;
    }
    public static Patient makePatient(String line) {
        if (line == null) {
            return null;
        }
        line = line.replace(",", " ");
        Scanner scanner = new Scanner(line);
        if (!scanner.hasNext()) {
            scanner.close();
            return null;
        }
        String last = scanner.next();
        if (!scanner.hasNext()) {
            scanner.close();
            return null;
        }
        String first = scanner.next();
        if (!scanner.hasNext()) {
            scanner.close();
            return null;
        }
        String dob = scanner.next();
        if (!scanner.hasNext()) {
            scanner.close();
            return null;
        }
        String uuid = scanner.next();
        if (scanner.hasNext()) {
            scanner.close();
            return null;
        }
        scanner.close();
        Date date = makeDate(dob);
        if (date == null) {
            return null;
        }
        Name name = new Name(first, last);
        PatientID id = new PatientID(name, date, uuid);
        return new Patient(id);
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
    private static Date makeDate(String dob) {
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
        if (date.getMonth() != month - 1 || date.getDate() != day || date.getYear() != year - 1900) {
            return null;
        }
        return date;
    }
}

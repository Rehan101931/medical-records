import java.util.Date;
import java.util.Scanner;

public class Prescription {

        private String medicineName;
        private Date dateIssued;
        private String dosage;
        private String prescriber;

        public Prescription(String medicineName, Date dateOfIssue, String dosage, String prescriber) {
            this.medicineName = medicineName;
            this.dateIssued = dateOfIssue;
            this.dosage = dosage;
            this.prescriber = prescriber;
        }

        public String getMedicineName() {
            return medicineName;
        }

        public Date getDateIssued() {
            return dateIssued;
        }

        public String getDosage() {
            return dosage;
        }

        public String getPrescriber() {
            return prescriber;
        }

        public String toString() {
            return "Medicine: " + medicineName +
                    " Date of Issue: " + dateIssued +
                    " Dosage: " + dosage +
                    " Prescriber: " + prescriber;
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
        if (date.getMonth() != month - 1 ||
                date.getDate() != day ||
                date.getYear() != year - 1900) {
            return null;
        }
        return date;
    }
    public static Prescription makePrescription(String line) {
        if (line == null) {
            return null;
        }
        String[] tokens = line.split(",");
        if (tokens.length != 6) {
            return null;
        }
        String medicineName = tokens[2].trim();
        String issueDate = tokens[3].trim();
        String dosage = tokens[4].trim();
        String prescriber = tokens[5].trim();
        Date date = makeDate(issueDate);
        if (date == null) {
            return null;
        }
        return new Prescription(medicineName, date,
                dosage, prescriber);
        }
    }

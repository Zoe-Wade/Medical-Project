import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class PrescriptionList {

    public class Iterator {

        public Iterator() {

        }

//        public Prescription peek() {
//            if (iteratonIndex < prescriptions.length) {
//                return prescriptions[iteratonIndex];
//            } else {
//                return null;
//            }
//        }
//
//        public Prescription next() {
//            PrescriptionList prescriptionList;
//            PatientList.Iterator iter;
//            if (iteratonIndex >= prescriptions.length || prescriptions[iteratonIndex] == null) {
//                head = next;
//                return head.data;
//            } else {
//                return prescriptions[iteratonIndex++];
//            }
//        }
//
//        protected Prescription append(Prescription prescription) {
//            if (iteratonIndex < prescriptions.length) {
//                iteratonIndex++;
//                add(prescription);
//            }
//            return prescription;
//        }
//
//        List mergesort(PatientList.Iterator list) {
//            while (iter1.peek() != null && iter2.peek() != null) {
//                if (iter1.peek().getDateOfIssue().before(iter2.peek().getDateOfIssue())) {
//                    this.append(iter1.next());
//                } else {
//                    this.append(iter2.next());
//                }
//            }
//            return null;
//        }
    }

    PrescriptionList list1, list2;
    PrescriptionList.Iterator iter1 = list1.new Iterator();
    PrescriptionList.Iterator iter2 = list2.new Iterator();
    private Prescription prescription = null;
    private ListRecord head;
    private ListRecord next;
    private ListRecord tail;
    private static final SimpleDateFormat DATE_TIME_FORMATTER = new SimpleDateFormat("dd-MM-yyyy");

    public PrescriptionList() {
        head = null;
        next = null;
        tail = null;
    }

    public Prescription getPrescription() {
        return prescription;
    }

    public void add( Prescription pr ) {
        ListRecord pBefore = head;
        ListRecord newRecord = next;
        newRecord.next = pBefore.next;
        pBefore.next = newRecord;
        while (pBefore.data.comesBefore(pBefore.data, newRecord.data)) {
            Prescription prescription = pr;
            pBefore = pBefore.next;
            pBefore.next = newRecord;
        }
    }

    public void delete(Prescription prescription) {
        ListRecord temp = head;
        ListRecord prev = null;

        if (temp == null) {
            return;
        }

        if (temp != null && temp.data == prescription) {
            head = temp.next;
            return;
        }

        while (temp != null && temp.data != prescription) {
            prev = temp;
            temp = temp.next;
        }

        prev.next = temp.next;
    }

    private class ListRecord {
        public Prescription data;
        public ListRecord next;
        public ListRecord( Prescription pr ) {
            data = pr;
            next = null;
        }
    }

    public void init() {
        //Resets iteration to the beginning of the list and prepares to iterate.
        ListRecord current = head;
        ListRecord end = tail;
        Iterator iterator;
        while (current.data != null) {
            current = head;
        }
    }

    public Prescription next(Prescription prescription) {
        //Return current data item and advances iteration to the next item in the list.
        ListRecord current = head;
        ListRecord newItem = next;
        if (current.data.comesBefore(current.data, newItem.data)) {
            current.data = newItem.data;
            return current.data;
        }
        //If iteration has reached the end of the list, returns null.
        return null;
    }

    public PrescriptionList contraindications(String CSV) {
        String[] tokens = CSV.split(" ");
        Contraindications contraindication = null;
        if (tokens.length != 2) {
            return null;
        }

        try {
            Date parsedDate = DATE_TIME_FORMATTER.parse(tokens[1]);
            contraindication = new Contraindications(tokens[0], tokens[1]);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
        Contraindications[] contraindicatedList = null;
        Prescription presc;
        Prescription nextPresc = null;
        Patient pat = null;
        Map<Contraindications, Integer> contra = new HashMap<>();

        //for each prescription in patient's list
        for (pat.getPrescriptionList().getPrescription()) {
            //if prescription is currently valid
            if (pat.getPrescriptionList().getPrescription() != null) {
                //look up list of contraindicated medicines
                long hashCode = 0;
                byte by = (byte)contraindication.charAt(0);
                hashCode |= by;
                by = (byte)contraindication.charAt(1);
                hashCode = ((long) by) << 0;
                if (contraindicatedList.equals(contraindication)) {
                    contraindication = contraindicatedList[by];
                }
                //add to contraindicated_list
                contra.put(contraindication, contraindicatedList[]);
                presc = nextPresc;
            }
        }
    }
}
    public PatientList contraindications() {
        PatientList contraindicated_list = null;
        Patient pat;
        //for each prescription in patient's list
        for (int i = 0; i++; contraindicated_list(pat)) {
            //if prescription is currently valid
            //look up list of contraindicated medicines
            //add to contraindicated_list
        }
    }
}

public class HospitalManagement {

    public static double calculateBill(
            int age,
            boolean emergency,
            boolean insurance,
            boolean followUp,
            double consultation,
            double lab,
            double medicines) {

        double consultationFee = consultation;

        if (emergency)
            consultationFee *= 1.50;

        if (age >= 60)
            consultationFee *= 0.80;

        if (followUp)
            consultationFee *= 0.50;

        double total = consultationFee + lab + medicines;

        double insuranceCoverage = 0;

        if (insurance)
            insuranceCoverage = total * 0.50;

        return total - insuranceCoverage;
    }

    public static void main(String[] args) {

        int age = 65;
        boolean emergency = false;
        boolean insurance = true;
        boolean followUp = false;

        double consultation = 1000;
        double lab = 500;
        double medicines = 800;

        double payable = calculateBill(
                age,
                emergency,
                insurance,
                followUp,
                consultation,
                lab,
                medicines);

        System.out.println("===== HOSPITAL BILL =====");
        System.out.println("Patient Age: " + age);
        System.out.println("Consultation: " + consultation);
        System.out.println("Lab Charges: " + lab);
        System.out.println("Medicine Charges: " + medicines);
        System.out.println("Insurance: " + insurance);
        System.out.printf("Patient Payable: %.2f%n", payable);
    }
}
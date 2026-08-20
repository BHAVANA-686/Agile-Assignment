public class HospitalManagementQA {

    static int passed = 0;
    static int failed = 0;

    static void test(String name, boolean result) {

        if (result) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static void main(String[] args) {

        System.out.println("===== HOSPITAL QA =====");

        double normal =
                HospitalManagement.calculateBill(
                        30, false, false, false,
                        1000, 500, 500);

        test("Normal patient", normal > 0);

        double emergency =
                HospitalManagement.calculateBill(
                        30, true, false, false,
                        1000, 500, 500);

        test("Emergency patient",
                emergency > normal);

        double senior =
                HospitalManagement.calculateBill(
                        65, false, false, false,
                        1000, 500, 500);

        test("Senior citizen discount",
                senior < normal);

        double insured =
                HospitalManagement.calculateBill(
                        30, false, true, false,
                        1000, 500, 500);

        test("Insurance coverage",
                insured < normal);

        double followUp =
                HospitalManagement.calculateBill(
                        30, false, false, true,
                        1000, 500, 500);

        test("Follow-up consultation",
                followUp < normal);

        test("Combined rules",
                HospitalManagement.calculateBill(
                        65, true, true, true,
                        1000, 500, 500) > 0);

        test("Lab charges included",
                HospitalManagement.calculateBill(
                        30, false, false, false,
                        1000, 1000, 500) > normal);

        test("Medicine charges included",
                HospitalManagement.calculateBill(
                        30, false, false, false,
                        1000, 500, 1000) > normal);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0)
            throw new AssertionError("Hospital QA failed");
    }
}
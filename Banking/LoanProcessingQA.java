public class LoanProcessingQA {

    static int passed = 0;
    static int failed = 0;

    static void test(String name, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static void main(String[] args) {

        System.out.println("===== BANKING QA TESTS =====");

        test("Minimum age rejected",
                !LoanProcessingSystem.approveLoan(
                        20, 50000, 10000, 750,
                        "Government", 100000));

        test("Maximum age accepted",
                LoanProcessingSystem.approveLoan(
                        60, 50000, 5000, 750,
                        "Government", 100000));

        test("Invalid salary handled",
                throwsException(() ->
                        LoanProcessingSystem.calculateDTI(0, 1000)));

        test("Poor credit score",
                !LoanProcessingSystem.approveLoan(
                        30, 50000, 5000, 500,
                        "Government", 50000));

        test("High DTI rejected",
                !LoanProcessingSystem.approveLoan(
                        30, 50000, 25000, 750,
                        "Private", 50000));

        test("Government employment",
                LoanProcessingSystem.calculateEligibleLoan(
                        50000, 750, "Government", 5000) > 0);

        test("Self-employed employment",
                LoanProcessingSystem.calculateEligibleLoan(
                        50000, 750, "Self-Employed", 5000) > 0);

        double emi = LoanProcessingSystem.calculateEMI(
                100000, 10, 1);

        test("EMI calculation",
                emi > 8700 && emi < 8800);

        test("Negative loan rejected",
                !LoanProcessingSystem.approveLoan(
                        30, 50000, 5000, 750,
                        "Government", -100));

        test("Existing loan threshold",
                !LoanProcessingSystem.approveLoan(
                        30, 50000, 300000, 750,
                        "Government", 10000));

        System.out.println("\n===== RESULT =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0)
            throw new AssertionError("Some banking QA tests failed");
    }

    interface TestCode {
        void run();
    }

    static boolean throwsException(TestCode code) {
        try {
            code.run();
            return false;
        } catch (Exception e) {
            return true;
        }
    }
}
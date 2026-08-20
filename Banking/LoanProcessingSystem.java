import java.util.Scanner;

public class LoanProcessingSystem {

    public static double calculateDTI(double salary, double existingLoan) {
        if (salary <= 0)
            throw new IllegalArgumentException("Salary must be positive");

        return (existingLoan / salary) * 100;
    }

    public static double calculateEligibleLoan(double salary, int creditScore,
                                               String employment, double existingLoan) {

        double multiplier;

        if (creditScore >= 750)
            multiplier = 8;
        else if (creditScore >= 650)
            multiplier = 6;
        else
            multiplier = 3;

        if (employment.equalsIgnoreCase("Government"))
            multiplier += 1;
        else if (employment.equalsIgnoreCase("Self-Employed"))
            multiplier -= 1;

        double eligible = salary * multiplier - existingLoan;

        return Math.max(0, eligible);
    }

    public static double calculateInterestRate(int creditScore) {
        if (creditScore >= 750)
            return 7.5;
        else if (creditScore >= 650)
            return 9.0;
        else
            return 12.0;
    }

    public static double calculateEMI(double principal, double annualRate,
                                      int tenureYears) {

        if (principal <= 0 || tenureYears <= 0)
            throw new IllegalArgumentException("Invalid loan details");

        double monthlyRate = annualRate / (12 * 100);
        int months = tenureYears * 12;

        return (principal * monthlyRate *
                Math.pow(1 + monthlyRate, months)) /
                (Math.pow(1 + monthlyRate, months) - 1);
    }

    public static boolean approveLoan(int age, double salary,
                                     double existingLoan, int creditScore,
                                     String employment, double requestedLoan) {

        double dti = calculateDTI(salary, existingLoan);
        double eligible = calculateEligibleLoan(
                salary, creditScore, employment, existingLoan
        );

        return age >= 21 &&
               age <= 60 &&
               salary >= 20000 &&
               creditScore >= 650 &&
               dti <= 40 &&
               existingLoan <= salary * 5 &&
               requestedLoan > 0 &&
               requestedLoan <= eligible;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Customer ID: ");
            String customerId = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();

            System.out.print("Monthly Salary: ");
            double salary = sc.nextDouble();

            System.out.print("Existing Loan Amount: ");
            double existingLoan = sc.nextDouble();

            System.out.print("Credit Score: ");
            int creditScore = sc.nextInt();

            sc.nextLine();

            System.out.print("Employment Type: ");
            String employment = sc.nextLine();

            System.out.print("Requested Loan Amount: ");
            double requestedLoan = sc.nextDouble();

            System.out.print("Loan Tenure (years): ");
            int tenure = sc.nextInt();

            double dti = calculateDTI(salary, existingLoan);
            double eligible = calculateEligibleLoan(
                    salary, creditScore, employment, existingLoan
            );

            double rate = calculateInterestRate(creditScore);

            System.out.println("\n===== LOAN REPORT =====");
            System.out.println("Customer ID: " + customerId);
            System.out.printf("Debt-to-Income Ratio: %.2f%%%n", dti);
            System.out.printf("Eligible Loan Amount: %.2f%n", eligible);
            System.out.printf("Interest Rate: %.2f%%%n", rate);

            if (approveLoan(age, salary, existingLoan, creditScore,
                    employment, requestedLoan)) {

                double emi = calculateEMI(requestedLoan, rate, tenure);

                System.out.println("Status: APPROVED");
                System.out.printf("Monthly EMI: %.2f%n", emi);

            } else {
                System.out.println("Status: REJECTED");
                System.out.println("Monthly EMI: Not Applicable");
            }

        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
        }

        sc.close();
    }
}
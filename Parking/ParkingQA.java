public class ParkingQA {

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

        System.out.println("===== PARKING QA =====");

        ParkingManagement.parkedVehicles.clear();

        test("Bike entry",
                ParkingManagement.enterVehicle(
                        "B001", "Bike"));

        test("Car entry",
                ParkingManagement.enterVehicle(
                        "C001", "Car"));

        test("Duplicate vehicle",
                !ParkingManagement.enterVehicle(
                        "C001", "Car"));

        test("Invalid vehicle type",
                !ParkingManagement.enterVehicle(
                        "X001", "Unknown"));

        test("Car fee",
                ParkingManagement.calculateFee(
                        "Car", 2, false, false,
                        false, false) > 0);

        test("Peak hour pricing",
                ParkingManagement.calculateFee(
                        "Car", 2, true, false,
                        false, false)
                >
                ParkingManagement.calculateFee(
                        "Car", 2, false, false,
                        false, false));

        test("VIP discount",
                ParkingManagement.calculateFee(
                        "Car", 2, false, true,
                        false, false)
                <
                ParkingManagement.calculateFee(
                        "Car", 2, false, false,
                        false, false));

        test("Lost ticket",
                ParkingManagement.calculateFee(
                        "Car", 2, false, false,
                        true, false) == 500);

        test("EV charging",
                ParkingManagement.calculateFee(
                        "EV", 2, false, false,
                        false, true) > 120);

        test("Overnight parking",
                ParkingManagement.calculateFee(
                        "SUV", 12, false, false,
                        false, false) > 0);

        test("Early exit",
                ParkingManagement.calculateFee(
                        "Bike", 1, false, false,
                        false, false) > 0);

        test("Vehicle exit",
                ParkingManagement.exitVehicle("B001"));

        ParkingManagement.parkedVehicles.clear();

        for (int i = 0; i < 5; i++) {
            ParkingManagement.enterVehicle(
                    "V" + i, "Car");
        }

        test("Full parking lot",
                !ParkingManagement.enterVehicle(
                        "V5", "Car"));

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0)
            throw new AssertionError("Parking QA failed");
    }
}
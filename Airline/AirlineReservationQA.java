public class AirlineReservationQA {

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

        System.out.println("===== AIRLINE QA =====");

        AirlineReservation.availableSeats = 5;

        test("Successful booking",
                AirlineReservation.bookPassenger("John"));

        test("Invalid passenger",
                !AirlineReservation.bookPassenger(""));

        double economy =
                AirlineReservation.calculateFare(
                        "Adult", "Economy");

        double business =
                AirlineReservation.calculateFare(
                        "Adult", "Business");

        test("Business fare higher",
                business > economy);

        double first =
                AirlineReservation.calculateFare(
                        "Adult", "First");

        test("First class fare higher",
                first > business);

        test("Child fare lower",
                AirlineReservation.calculateFare(
                        "Child", "Economy") < economy);

        test("Senior fare lower",
                AirlineReservation.calculateFare(
                        "Senior", "Economy") < economy);

        test("Baggage within limit",
                AirlineReservation.baggageCharge(15) == 0);

        test("Excess baggage",
                AirlineReservation.baggageCharge(20) > 0);

        test("Refund calculation",
                AirlineReservation.calculateRefund(
                        5000, 20) > 0);

        test("Late cancellation no refund",
                AirlineReservation.calculateRefund(
                        5000, 1) == 0);

        AirlineReservation.availableSeats = 0;

        test("Fully booked flight",
                !AirlineReservation.bookPassenger("Alice"));

        AirlineReservation.availableSeats = 2;

        double dynamic =
                AirlineReservation.calculateFare(
                        "Adult", "Economy");

        test("Dynamic pricing",
                dynamic > 5000);

        AirlineReservation.cancelBooking();

        test("Cancellation",
                AirlineReservation.availableSeats == 3);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0)
            throw new AssertionError("Airline QA failed");
    }
}
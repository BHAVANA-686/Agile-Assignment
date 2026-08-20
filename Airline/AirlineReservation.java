public class AirlineReservation {

    static int availableSeats = 5;
    static double baseFare = 5000;

    public static double calculateFare(
            String passengerType,
            String flightClass) {

        double fare = baseFare;

        if (availableSeats <= 2)
            fare *= 1.30;
        else if (availableSeats <= 5)
            fare *= 1.10;

        if (flightClass.equalsIgnoreCase("Business"))
            fare *= 2;
        else if (flightClass.equalsIgnoreCase("First"))
            fare *= 3;

        if (passengerType.equalsIgnoreCase("Child"))
            fare *= 0.75;
        else if (passengerType.equalsIgnoreCase("Senior"))
            fare *= 0.80;

        return fare;
    }

    public static boolean bookPassenger(String passenger) {

        if (passenger == null || passenger.trim().isEmpty())
            return false;

        if (availableSeats <= 0)
            return false;

        availableSeats--;
        return true;
    }

    public static double calculateRefund(
            double fare, int daysBeforeTravel) {

        if (daysBeforeTravel >= 15)
            return fare * 0.90;

        if (daysBeforeTravel >= 7)
            return fare * 0.75;

        if (daysBeforeTravel >= 2)
            return fare * 0.50;

        return 0;
    }

    public static double baggageCharge(double baggageKg) {

        if (baggageKg <= 15)
            return 0;

        return (baggageKg - 15) * 500;
    }

    public static void cancelBooking() {
        availableSeats++;
    }

    public static void main(String[] args) {

        String passenger = "Customer";

        double fare =
                calculateFare("Adult", "Economy");

        System.out.println("===== AIRLINE RESERVATION =====");

        if (bookPassenger(passenger)) {

            System.out.println("Booking Successful");
            System.out.printf("Fare: %.2f%n", fare);

            double baggage =
                    baggageCharge(20);

            System.out.printf(
                    "Baggage Charge: %.2f%n", baggage);

            double refund =
                    calculateRefund(fare, 10);

            System.out.printf(
                    "Possible Refund: %.2f%n", refund);

        } else {
            System.out.println("Booking Failed");
        }
    }
}
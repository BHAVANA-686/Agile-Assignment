import java.util.*;

public class ParkingManagement {

    static Map<String, String> parkedVehicles =
            new HashMap<>();

    static Map<String, Double> baseRate =
            new HashMap<>();

    static {
        baseRate.put("Bike", 20.0);
        baseRate.put("Car", 50.0);
        baseRate.put("SUV", 70.0);
        baseRate.put("Truck", 100.0);
        baseRate.put("EV", 60.0);
    }

    public static boolean enterVehicle(
            String vehicleNumber,
            String type) {

        if (!baseRate.containsKey(type))
            return false;

        if (parkedVehicles.containsKey(vehicleNumber))
            return false;

        if (parkedVehicles.size() >= 5)
            return false;

        parkedVehicles.put(vehicleNumber, type);
        return true;
    }

    public static double calculateFee(
            String type,
            int hours,
            boolean peakHour,
            boolean vip,
            boolean lostTicket,
            boolean evCharging) {

        if (!baseRate.containsKey(type))
            throw new IllegalArgumentException(
                    "Invalid vehicle type");

        if (hours < 0)
            throw new IllegalArgumentException(
                    "Invalid parking duration");

        double fee;

        if (lostTicket) {
            fee = 500;
        } else {
            fee = baseRate.get(type) * Math.max(1, hours);
        }

        if (peakHour)
            fee *= 1.50;

        if (vip)
            fee *= 0.80;

        if (evCharging && type.equalsIgnoreCase("EV"))
            fee += 30;

        return fee;
    }

    public static boolean exitVehicle(
            String vehicleNumber) {

        return parkedVehicles.remove(
                vehicleNumber) != null;
    }

    public static void main(String[] args) {

        System.out.println(
                "===== SMART PARKING =====");

        boolean parked =
                enterVehicle("TN01AB1234", "Car");

        System.out.println(
                "Vehicle Entry: " + parked);

        double fee =
                calculateFee(
                        "Car",
                        3,
                        true,
                        false,
                        false,
                        false);

        System.out.printf(
                "Parking Fee: %.2f%n", fee);

        boolean exit =
                exitVehicle("TN01AB1234");

        System.out.println(
                "Vehicle Exit: " + exit);
    }
}
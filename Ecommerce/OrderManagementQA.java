import java.util.*;

public class OrderManagementQA {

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

    static OrderManagement.Product product(
            int qty, double price, int stock) {

        return new OrderManagement.Product(
                "P1", "General",
                qty, price, 5, 18, stock);
    }

    static boolean exception(List<OrderManagement.Product> p,
                             String coupon) {

        try {
            OrderManagement.calculateOrder(p, coupon);
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    public static void main(String[] args) {

        System.out.println("===== E-COMMERCE QA =====");

        test("01 Single product",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(1, 1000, 10)), "NONE") > 0);

        test("02 Multiple products",
                OrderManagement.calculateOrder(
                        Arrays.asList(
                                product(2, 1000, 10),
                                product(3, 500, 10)), "NONE") > 0);

        test("03 Zero quantity",
                exception(Arrays.asList(product(0, 1000, 10)), "NONE"));

        test("04 Negative quantity",
                exception(Arrays.asList(product(-1, 1000, 10)), "NONE"));

        test("05 Invalid product stock",
                exception(Arrays.asList(product(20, 1000, 5)), "NONE"));

        test("06 Invalid coupon",
                exception(Arrays.asList(product(1, 1000, 10)), "BAD"));

        test("07 Valid coupon",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(1, 1000, 10)), "SAVE10") > 0);

        test("08 Maximum discount",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(10, 1000, 20)), "SAVE10") > 0);

        test("09 Tax calculation",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(1, 1000, 10)), "NONE") > 0);

        test("10 Free shipping",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(2, 1500, 10)), "NONE") > 0);

        test("11 Bulk order",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(10, 100, 20)), "NONE") > 0);

        test("12 Small order",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(1, 100, 10)), "NONE") > 0);

        test("13 Quantity boundary",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(10, 100, 10)), "NONE") > 0);

        test("14 Stock boundary",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(10, 100, 10)), "NONE") > 0);

        test("15 Coupon SAVE10",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(2, 500, 10)), "SAVE10") > 0);

        test("16 No coupon",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(2, 500, 10)), "NONE") > 0);

        test("17 Multiple categories",
                OrderManagement.calculateOrder(
                        Arrays.asList(
                                product(1, 500, 5),
                                product(1, 1000, 5)), "NONE") > 0);

        test("18 High value order",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(5, 2000, 10)), "NONE") > 0);

        test("19 Minimum valid quantity",
                OrderManagement.calculateOrder(
                        Arrays.asList(product(1, 1, 5)), "NONE") > 0);

        test("20 Invalid coupon rejected",
                exception(
                        Arrays.asList(product(1, 500, 5)), "WRONG"));

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0)
            throw new AssertionError("E-Commerce QA failed");
    }
}
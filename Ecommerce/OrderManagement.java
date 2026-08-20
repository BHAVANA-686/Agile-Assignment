import java.util.*;

public class OrderManagement {

    static class Product {
        String id;
        String category;
        int quantity;
        double price;
        double discount;
        double tax;
        int stock;

        Product(String id, String category, int quantity,
                double price, double discount, double tax, int stock) {

            this.id = id;
            this.category = category;
            this.quantity = quantity;
            this.price = price;
            this.discount = discount;
            this.tax = tax;
            this.stock = stock;
        }
    }

    public static double calculateOrder(List<Product> products,
                                        String coupon) {

        double subtotal = 0;
        double discount = 0;
        double taxAmount = 0;
        int totalQuantity = 0;

        for (Product p : products) {

            if (p.quantity <= 0)
                throw new IllegalArgumentException("Invalid quantity");

            if (p.quantity > p.stock)
                throw new IllegalArgumentException(
                        "Out of stock: " + p.id);

            double amount = p.quantity * p.price;

            subtotal += amount;
            totalQuantity += p.quantity;

            discount += amount * p.discount / 100;
        }

        if (coupon.equalsIgnoreCase("SAVE10"))
            discount += subtotal * 0.10;
        else if (!coupon.equalsIgnoreCase("NONE"))
            throw new IllegalArgumentException("Invalid coupon");

        if (totalQuantity >= 10)
            discount += subtotal * 0.05;

        double maximumDiscount = subtotal * 0.30;

        if (discount > maximumDiscount)
            discount = maximumDiscount;

        double afterDiscount = subtotal - discount;

        taxAmount = afterDiscount * 0.18;

        double shipping;

        if (afterDiscount >= 2000)
            shipping = 0;
        else
            shipping = 100;

        return afterDiscount + taxAmount + shipping;
    }

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product(
                "P101", "Electronics",
                2, 1500, 5, 18, 10));

        products.add(new Product(
                "P102", "Books",
                3, 500, 10, 5, 10));

        Scanner sc = new Scanner(System.in);

        System.out.print("Coupon Code: ");
        String coupon = sc.nextLine();

        try {

            double total = calculateOrder(products, coupon);

            System.out.printf(
                    "Final Order Amount: %.2f%n", total);

        } catch (Exception e) {
            System.out.println("Order Error: " + e.getMessage());
        }

        sc.close();
    }
}
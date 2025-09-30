import java.util.*;

// Encapsulated Product class
class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void display() {
        System.out.println("Product: " + name + ", Price: " + price + ", Quantity: " + quantity);
    }
}

// Discount - Polymorphism
abstract class Discount {
    public abstract double applyDiscount(double total, List<Product> products);
}

class FestiveDiscount extends Discount {
    public double applyDiscount(double total, List<Product> products) {
        return total * 0.90; // 10% off
    }
}

class BulkDiscount extends Discount {
    public double applyDiscount(double total, List<Product> products) {
        boolean isBulk = false;
        for (Product p : products) {
            if (p.getQuantity() > 5) {
                isBulk = true;
                break;
            }
        }
        return isBulk ? total * 0.80 : total; // 20% off if any product qty > 5
    }
}

// Payment Interface
interface Payment {
    void pay(double amount);
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Total Amount Payable: " + amount);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Product> cart = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            String[] input = sc.nextLine().split(" ");
            String name = input[0];
            double price = Double.parseDouble(input[1]);
            int qty = Integer.parseInt(input[2]);

            Product p = new Product(name, price, qty);
            cart.add(p);
        }

        String discountType = sc.nextLine();

        double total = 0;
        for (Product p : cart) {
            p.display();
            total += p.getTotalPrice();
        }

        Discount discount;
        if (discountType.equalsIgnoreCase("festive")) {
            discount = new FestiveDiscount();
        } else {
            discount = new BulkDiscount();
        }

        double discountedTotal = discount.applyDiscount(total, cart);

        Payment payment = new CardPayment();
        payment.pay(discountedTotal);
    }
}

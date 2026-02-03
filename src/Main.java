import java.util.*;

// =======================
// ORDER (SRP)
// =======================

class OrderItem {
    private String name;
    private int quantity;
    private double price;

    public OrderItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public double getTotalPrice() {
        return quantity * price;
    }
}

class Order {
    private List<OrderItem> items = new ArrayList<>();
    private IPayment payment;
    private IDelivery delivery;

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setPayment(IPayment payment) {
        this.payment = payment;
    }

    public void setDelivery(IDelivery delivery) {
        this.delivery = delivery;
    }

    public IPayment getPayment() {
        return payment;
    }

    public IDelivery getDelivery() {
        return delivery;
    }
}

// =======================
// PAYMENT (OCP, LSP, DIP)
// =======================

interface IPayment {
    void processPayment(double amount);
}

class CreditCardPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class PayPalPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}

class BankTransferPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using Bank Transfer");
    }
}

// =======================
// DELIVERY (OCP, LSP, DIP)
// =======================

interface IDelivery {
    void deliverOrder(Order order);
}

class CourierDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order delivered by Courier");
    }
}

class PostDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order delivered by Post");
    }
}

class PickUpPointDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order delivered to Pick-up Point");
    }
}

// =======================
// NOTIFICATIONS (ISP, DIP)
// =======================

interface INotification {
    void sendNotification(String message);
}

class EmailNotification implements INotification {
    public void sendNotification(String message) {
        System.out.println("Email notification: " + message);
    }
}

class SmsNotification implements INotification {
    public void sendNotification(String message) {
        System.out.println("SMS notification: " + message);
    }
}

// =======================
// DISCOUNTS (OCP)
// =======================

interface DiscountRule {
    double apply(double totalAmount);
}

class PercentageDiscount implements DiscountRule {
    public double apply(double totalAmount) {
        return totalAmount * 0.9; // 10% discount
    }
}

class FixedDiscount implements DiscountRule {
    public double apply(double totalAmount) {
        return totalAmount - 20;
    }
}

class DiscountCalculator {
    private List<DiscountRule> rules = new ArrayList<>();

    public void addRule(DiscountRule rule) {
        rules.add(rule);
    }

    public double calculate(double amount) {
        double result = amount;
        for (DiscountRule rule : rules) {
            result = rule.apply(result);
        }
        return result;
    }
}

// =======================
// SERVICES (SRP, DIP)
// =======================

class OrderPriceService {
    public double calculateTotal(Order order) {
        double total = 0;
        for (OrderItem item : order.getItems()) {
            total += item.getTotalPrice();
        }
        return total;
    }
}

class NotificationService {
    private List<INotification> notifications;

    public NotificationService(List<INotification> notifications) {
        this.notifications = notifications;
    }

    public void notifyClient(String message) {
        for (INotification notification : notifications) {
            notification.sendNotification(message);
        }
    }
}

// =======================
// MAIN (Usage example)
// =======================

public class Main {
    public static void main(String[] args) {

        // Create order
        Order order = new Order();
        order.addItem(new OrderItem("Laptop", 1, 800));
        order.addItem(new OrderItem("Mouse", 2, 50));

        // Calculate base price
        OrderPriceService priceService = new OrderPriceService();
        double total = priceService.calculateTotal(order);

        // Apply discounts
        DiscountCalculator discountCalculator = new DiscountCalculator();
        discountCalculator.addRule(new PercentageDiscount());
        double finalPrice = discountCalculator.calculate(total);

        // Payment & delivery
        order.setPayment(new CreditCardPayment());
        order.setDelivery(new CourierDelivery());

        order.getPayment().processPayment(finalPrice);
        order.getDelivery().deliverOrder(order);

        // Notifications
        List<INotification> notifications = new ArrayList<>();
        notifications.add(new EmailNotification());
        notifications.add(new SmsNotification());

        NotificationService notificationService =
                new NotificationService(notifications);

        notificationService.notifyClient("Your order has been successfully processed!");
    }
}

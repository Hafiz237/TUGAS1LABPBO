package edu_commerce;

public class Order {
    private String orderId;
    private String customerName;
    private double total;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    public class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }

        public String getProductName() { return productName; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
    }

    public double hitungTotal(OrderItem[] items) {
        this.total = 0;
        for (OrderItem item : items) {
            this.total += item.getSubtotal();
        }
        return this.total;
    }

    public void tampilkanRincian(OrderItem[] items) {
        System.out.println("ID Order      : " + orderId);
        System.out.println("Nama Pelanggan: " + customerName);
        System.out.println("--------------------------------------------------");
        System.out.printf("%-20s | %-10s | %-5s | %-10s\n", "Produk", "Harga", "Qty", "Subtotal");
        System.out.println("--------------------------------------------------");

        for (OrderItem item : items) {
            System.out.printf("%-20s | %-10.0f | %-5d | %-10.0f\n",
                    item.getProductName(), item.getPrice(), item.getQuantity(), item.getSubtotal());
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL KESELURUHAN: Rp %,.0f\n", hitungTotal(items));
    }
}

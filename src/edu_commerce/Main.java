package edu_commerce;

public class Main {
    public static void main(String[] args) {
        Order orderBaru = new Order("ORD-2026-001", "Budi Darmawan");

        Order.OrderItem item1 = orderBaru.new OrderItem("Laptop", 15000000, 1);
        Order.OrderItem item2 = orderBaru.new OrderItem("Mouse", 350000, 2);
        Order.OrderItem item3 = orderBaru.new OrderItem("Keyboard", 850000, 1);

        Order.OrderItem[] daftarItem = {item1, item2, item3};

        orderBaru.tampilkanRincian(daftarItem);
    }
}

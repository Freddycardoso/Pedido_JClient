package src.application;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Scanner;

import src.entities.Client;
import src.entities.Order;
import src.entities.OrderItem;
import src.entities.Product;
import src.entities.enums.OrderStatus;

import java.util.Date;

public class Program {

    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Enter client data:");
        System.out.print("Name: ");
        String clientName = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Birth date (dd/MM/yyyy): ");
        Date birthDate = sdf.parse(sc.nextLine());

        Client client = new Client(clientName, email, birthDate);
        Order order = new Order(new Date(), OrderStatus.PROCESSING, client);

        System.out.println("Enter order data:");
        System.out.print("Status: " + OrderStatus.PROCESSING);
        System.out.println();
        System.out.print("How many itens to this order: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter #" + i + " item data:");
            System.out.print("Product name: ");
            String productName = sc.nextLine();
            System.out.print("Product price: ");
            double productPrice = sc.nextDouble();
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();

            Product product = new Product(productName, productPrice);
            OrderItem orderItem = new OrderItem(quantity, productPrice, product);
            order.addItem(orderItem);
        }

        System.out.println();
        System.out.println("ORDER SUMMARY:");
        System.out.println("Order moment: " + sdf.format(order.getMoment()));
        System.out.println("Order status: " + order.getStatus());
        System.out.println(
                "Client: " + order.getClient().getName() + " (" + sdf.format(order.getClient().getBirthDate()) + ") - "
                        + order.getClient().getEmail());
        System.out.println("Order items:");
        for (OrderItem item : order.getItems()) {
            System.out.println(item.getQuantity() + " - " + item.getProduct().getName() + " $"
                    + String.format("%.2f", item.subTotal()));
        }
        System.out.println("Total price: $" + String.format("%.2f", order.total()));
    }

}

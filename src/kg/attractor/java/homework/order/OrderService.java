package kg.attractor.java.homework.order;

import kg.attractor.java.homework.domain.Order;

import java.util.List;

import static java.util.stream.Collectors.toList;

public class OrderService {

    public static void printOrders(List<Order> orders) {
        orders.forEach(order -> System.out.println(
                "Customer: " + order.getCustomer().getFullName()
                        + ", total: " + order.getTotal()
                        + ", home delivery: " + order.isHomeDelivery()
        ));
    }

    public static List<Order> getMostExpensiveOrders(List<Order> orders, int n) {
        return orders.stream()
                .sorted((o1, o2) -> Double.compare(o2.getTotal(), o1.getTotal()))
                .limit(n)
                .collect(toList());
    }

    public static List<Order> getCheapestOrders(List<Order> orders, int n) {
        return orders.stream()
                .sorted((o1, o2) -> Double.compare(o1.getTotal(), o2.getTotal()))
                .limit(n)
                .collect(toList());
    }

    public static List<Order> getHomeDeliveryOrders(List<Order> orders) {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .collect(toList());
    }

    public static Order getMostExpensiveHomeDeliveryOrder(List<Order> orders) {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .max((o1, o2) -> Double.compare(o1.getTotal(), o2.getTotal()))
                .orElse(null);
    }

    public static Order getCheapestHomeDeliveryOrder(List<Order> orders) {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .min((o1, o2) -> Double.compare(o1.getTotal(), o2.getTotal()))
                .orElse(null);
    }

    public static List<Order> getOrdersByPriceRange(
            List<Order> orders, double minPrice, double maxPrice) {

        return orders.stream()
                .filter(order -> order.getTotal() >= minPrice
                        && order.getTotal() <= maxPrice)
                .collect(toList());
    }

    public static double getTotalOrdersPrice(List<Order> orders) {
        return orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }

    public static List<String> getUniqueCustomerEmails(List<Order> orders) {
        return orders.stream()
                .map(order -> order.getCustomer().getEmail())
                .distinct()
                .collect(toList());
    }

}

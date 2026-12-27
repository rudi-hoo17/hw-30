package kg.attractor.java.homework.customer;

import kg.attractor.java.homework.domain.Order;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import kg.attractor.java.homework.domain.Customer;

public class CustomerService {

    public static Map<String, List<Order>> groupOrdersByCustomer(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer().getFullName()
                ));
    }

    public static Map<String, Double> getTotalOrdersByCustomer(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer().getFullName(),
                        Collectors.summingDouble(Order::getTotal)
                ));
    }

    public static Customer  getCustomerWithMaxTotal(List<Order> orders) {
        String customerName = getTotalOrdersByCustomer(orders).entrySet().stream()
                .max((e1, e2) -> Double.compare(e1.getValue(), e2.getValue()))
                .map(Map.Entry::getKey)
                .orElse(null);

        return orders.stream()
                .filter(order -> order.getCustomer().getFullName().equals(customerName))
                .map(Order::getCustomer)
                .findFirst()
                .orElse(null);
    }

    public static Customer  getCustomerWithMinTotal(List<Order> orders) {
        String customerName = getTotalOrdersByCustomer(orders).entrySet().stream()
                .min((e1, e2) -> Double.compare(e1.getValue(), e2.getValue()))
                .map(Map.Entry::getKey)
                .orElse(null);

        return orders.stream()
                .filter(order -> order.getCustomer().getFullName().equals(customerName))
                .map(Order::getCustomer)
                .findFirst()
                .orElse(null);
    }
}

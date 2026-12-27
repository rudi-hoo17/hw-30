package kg.attractor.java.homework;

import kg.attractor.java.homework.customer.CustomerService;
import kg.attractor.java.homework.domain.Order;
import kg.attractor.java.homework.item.ItemService;
import kg.attractor.java.homework.order.OrderService;

import java.util.List;

public class HomeworkRunner {

    public static void run() {

        List<Order> orders = RestaurantOrders.read("orders_100.json").getOrders();

        orders.forEach(Order::calculateTotal);

        System.out.println("========== ЗАКАЗЫ ==========");

        System.out.println("\nВсе заказы:");
        OrderService.printOrders(orders);

        System.out.println("\n5 самых дорогих заказов:");
        OrderService.printOrders(OrderService.getMostExpensiveOrders(orders, 5));

        System.out.println("\n5 самых дешёвых заказов:");
        OrderService.printOrders(OrderService.getCheapestOrders(orders, 5));

        System.out.println("\nЗаказы с доставкой на дом:");
        OrderService.printOrders(OrderService.getHomeDeliveryOrders(orders));

        System.out.println("\nСамый дорогой заказ с доставкой на дом:");
        OrderService.printOrders(
                java.util.List.of(OrderService.getMostExpensiveHomeDeliveryOrder(orders)));

        System.out.println("\nСамый дешёвый заказ с доставкой на дом:");
        OrderService.printOrders(
                java.util.List.of(OrderService.getCheapestHomeDeliveryOrder(orders))
        );

        System.out.println("\nКоличество заказов в выбранном диапазоне цен:");
        System.out.println(
                OrderService.getOrdersByPriceRange(orders, 0, Double.MAX_VALUE).size()
        );

        System.out.println("\nОбщая стоимость всех заказов:");
        System.out.println(OrderService.getTotalOrdersPrice(orders));

        System.out.println("\nУникальные адреса электронной почты клиентов:");
        System.out.println(OrderService.getUniqueCustomerEmails(orders));

        System.out.println("\n========== КЛИЕНТЫ ==========");

        System.out.println("\nЗаказы, сгруппированные по клиентам:");
        CustomerService.groupOrdersByCustomer(orders)
                .forEach((name, customerOrders) ->
                        System.out.println(name + ": " + customerOrders.size() + " заказ(ов)")
                );

        System.out.println("\nОбщая стоимость заказов каждого клиента:");
        CustomerService.getTotalOrdersByCustomer(orders)
                .forEach((name, total) ->
                        System.out.println(name + ": " + String.format("%.2f", total)));

        System.out.println("\nКлиент с максимальной общей суммой заказов:");
        System.out.println(CustomerService.getCustomerWithMaxTotal(orders).getFullName());

        System.out.println("\nКлиент с минимальной общей суммой заказов:");
        System.out.println(CustomerService.getCustomerWithMinTotal(orders).getFullName());

        System.out.println("\n========== ТОВАРЫ ==========");

        System.out.println("\nКоличество проданных товаров:");
        ItemService.getSoldItems(orders)
                .forEach((name, amount) ->
                        System.out.println(name + ": " + amount + " шт."));
    }
}

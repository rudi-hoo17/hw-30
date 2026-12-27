package kg.attractor.java.homework.item;

import kg.attractor.java.homework.domain.Item;
import kg.attractor.java.homework.domain.Order;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ItemService {
    public static Map<String, Integer> getSoldItems(List<Order> orders) {
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item::getName,
                        Collectors.summingInt(Item::getAmount)
                ));
    }
}

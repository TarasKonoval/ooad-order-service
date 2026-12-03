package ua.edu.ucu.apps.orders.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

/**
 * Our own observer: writes one log line per status change. Added without touching Order.
 * By default the lines go to standard output; a test can pass its own sink.
 */
public class LoggingOrderObserver implements OrderObserver {
    private final Consumer<String> sink;
    private final List<String> lines = new ArrayList<>();

    public LoggingOrderObserver() {
        this(System.out::println);
    }

    public LoggingOrderObserver(Consumer<String> sink) {
        this.sink = sink;
    }

    @Override
    public void update(Order order, OrderStatus status) {
        String line = String.format(Locale.ROOT, "[order-log] order #%d -> %s (total %.2f)",
                order.getId(), status, order.calculateTotalPrice());
        lines.add(line);
        sink.accept(line);
    }

    public List<String> getLines() {
        return List.copyOf(lines);
    }
}

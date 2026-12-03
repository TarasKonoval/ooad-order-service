package ua.edu.ucu.apps.orders.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.orders.delivery.PostDeliveryStrategy;
import ua.edu.ucu.apps.orders.payment.CreditCardPaymentStrategy;
import ua.edu.ucu.apps.orders.payment.PayPalPaymentStrategy;

/** Our own test for the extra observer (the given tests are not changed). */
class LoggingOrderObserverTest {

    @Test
    void logsEveryStatusChange() {
        List<String> out = new ArrayList<>();
        LoggingOrderObserver logger = new LoggingOrderObserver(out::add);
        Order order = new Order();
        order.addItem(new Item("Rose", 25));
        order.setPaymentStrategy(new PayPalPaymentStrategy("a@b.ua"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.subscribe(logger);
        order.processOrder();
        assertEquals(2, out.size());
        assertTrue(out.get(0).endsWith("PAID (total 25.00)"), out.get(0));
        assertTrue(out.get(1).contains("SHIPPED"));
        assertEquals(out, logger.getLines());
    }

    @Test
    void logsDeclinedPayment() {
        List<String> out = new ArrayList<>();
        Order order = new Order();
        order.addItem(new Item("Rose", 25));
        order.setPaymentStrategy(new CreditCardPaymentStrategy("1234"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.subscribe(new LoggingOrderObserver(out::add));
        order.processOrder();
        assertEquals(1, out.size());
        assertTrue(out.get(0).contains("PAYMENT_FAILED"));
    }
}

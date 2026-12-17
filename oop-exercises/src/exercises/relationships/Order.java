package exercises.relationships;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final String customer;
    private final List<OrderLine> lines = new ArrayList<>();

    public Order(String customer) {
        this.customer = customer;
    }

    public String getCustomer() {
        return customer;
    }

    public void addLine(String product, int quantity, long unitPriceCents) {
        lines.add(new OrderLine(product, quantity, unitPriceCents));
    }

    public long totalCents() {
        long total = 0;

        for (OrderLine line : lines) {
            total += line.totalCents();
        }

        return total;
    }

    public List<OrderLine> getLines() {
        return Collections.unmodifiableList(lines);
    }
}

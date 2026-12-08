import java.util.*;

class OrderProcessor implements Runnable {
    private List<String> order;
    private Map<String, Double> menu;
    private MongoDBHandler dbHandler;

    public OrderProcessor(List<String> order, Map<String, Double> menu, MongoDBHandler dbHandler) {
        this.order = order;
        this.menu = menu;
        this.dbHandler = dbHandler;
    }

    @Override
    public void run() {
        double total = 0;
        try {
            for (String item : order) {
                if (!menu.containsKey(item)) {
                    throw new InvalidOrderException("Item not found: " + item);
                }
                total += menu.get(item);
            }
            dbHandler.saveOrder(order, total);
            System.out.println("Order processed: " + order + " Total: " + total);
        } catch (InvalidOrderException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


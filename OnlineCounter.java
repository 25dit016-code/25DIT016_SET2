package kitchen.model;

public class OnlineCounter extends Counter {

    private static final int DELIVERY_CHARGE = 40;

    public OnlineCounter(String[] items, DaySales daySales) {
        super("Online", items, daySales);
    }

    @Override
    public int extraCharge() {
        return DELIVERY_CHARGE;
    }
}

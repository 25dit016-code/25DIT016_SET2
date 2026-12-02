package kitchen.model;

public class DineInCounter extends Counter {

    private static final int SERVICE_CHARGE = 20;

    public DineInCounter(String[] items, DaySales daySales) {
        super("Dine-in", items, daySales);
    }

    @Override
    public int extraCharge() {
        return SERVICE_CHARGE;
    }
}

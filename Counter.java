package kitchen.model;

public abstract class Counter implements Runnable {

    private final String name;
    private final String[] items;
    private final DaySales daySales;

    private int bills;
    private int rejected;
    private int amount;

    public Counter(String name, String[] items, DaySales daySales) {
        this.name = name;
        this.items = (items != null) ? items.clone() : new String[0];
        this.daySales = daySales;
    }

    public abstract int extraCharge();

    @Override
    public void run() {
        for (int i = 0; i < items.length; i++) {
            String item = items[i];
            try {
                int price = Menu.price(item) + extraCharge();
                Thread.sleep(50);
                int billNo = daySales.issueBill(price);
                bills++;
                amount += price;
                System.out.println(String.format("B%02d %s %s Rs. %d", billNo, name, item, price));
            } catch (ItemUnavailableException e) {
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}

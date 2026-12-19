public class CashRegister {
    private double purchase;
    private double payment;
    private int itemCount;

    public CashRegister() {
        purchase = 0;
        payment = 0;
        itemCount = 0;
    }

    public void recordPurchase(double amount) {
        purchase += amount;
        itemCount++;
    }

    public void receivePayment(double amount) {
        payment += amount;
    }

    public double giveChange() {
        double change = payment - purchase;
        purchase = 0;
        payment = 0;
        itemCount = 0;
        return change;
    }

    public int getItemCount() {
        return itemCount;
    }

    public static int countTotal(CashRegister[] registers) {
        int totalItems = 0;
        for (CashRegister register : registers) {
            if (register != null) {
                totalItems += register.getItemCount();
            }
        }
        return totalItems;
    }

    @Override
    public String toString() {
        return "CashRegister[purchase=" + purchase + ", payment=" + payment + ", itemCount=" + itemCount + "]";
    }
    public static void main(String[] args) {
        CashRegister r1 = new CashRegister();
        r1.recordPurchase(15.50);
        r1.recordPurchase(4.25);
        r1.recordPurchase(5.50);

        CashRegister r2 = new CashRegister();
        r2.recordPurchase(10.00);
        r2.recordPurchase(22.00);
        r2.recordPurchase(5.75);

        System.out.println("Register 1 items: " + r1.getItemCount());
        System.out.println("Register 2 items: " + r2.getItemCount()); 

        CashRegister[] allRegisters = { r1, r2 };
        System.out.println("Total items across registers: " + CashRegister.countTotal(allRegisters)); 
    }
}

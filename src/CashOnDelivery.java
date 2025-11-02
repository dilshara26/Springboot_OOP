public class CashOnDelivery extends Payment {
    public String address;

    public CashOnDelivery(String paymentId, double amount, String address) {
        super(paymentId, amount);
        this.address = address;
    }

    @Override
    public void processPayment() {
        System.out.println("Cash will be collected at delivery address: " );

    }

    public void thankyou(){
        System.out.println("tHANK YOU");
    }

    @Override
    public void billingAddress() {

    }
}
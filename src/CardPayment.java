
// Subclass 1 – Card Payment
class CardPayment extends Payment implements Discount  {

    public String cardNumber;

    public CardPayment(String paymentId, double amount, String cardNumber) {
        super(paymentId, amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing payments from CardPayment Class of a value " + this.amount );

    }

    public void getCardHolderAddress(){
        System.out.println("Getting cardholder info");
    }


    @Override
    public void setDiscountValue(int value) {

    }

    @Override
    public void verifyDiscountWithUserService(String email) {

    }

    @Override
    public void billingAddress() {

    }
}
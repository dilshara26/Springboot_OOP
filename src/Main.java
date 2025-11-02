//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //upcasting
        CardPayment cp = new CardPayment("dddd",45,"v3444w");
//        cp.processPayment();
//        cp.showPaymentInfo();

        OrderHandlingUserManagement om = new OrderHandlingUserManagement();

        om.manageInfo();



    }
}
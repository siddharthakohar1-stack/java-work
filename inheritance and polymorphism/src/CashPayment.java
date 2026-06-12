public class CashPayment extends PaymentGateway {

    @Override
    public void ProcessPayment(double amount){
        System.out.println("Processing Cash Payment");

    }
}

public class CreditCardPayment extends CashPayment{

    @Override
    public void ProcessPayment(double amount){
        double fee = amount * 0.02;
        double total = amount + fee;
        System.out.println("Processing Credit Card Payment");
    }
}

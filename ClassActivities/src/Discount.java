import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        double discount = price * 0.10;
        double finalPrice = price - discount;

        System.out.println("Discount: Rs. " + discount);
        System.out.println("Final Price: Rs. " + finalPrice);

        sc.close();
    }
}

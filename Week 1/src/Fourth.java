import java.util.Scanner;

public class Fourth {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter three numbers:");
        int n1 = input.nextInt();
        int n2 = input.nextInt();
        int n3 = input.nextInt();

        int smallest;
        if (n1 < n2 && n1 < n3) {
            smallest = n1;
        } else if (n2 < n1 && n2 < n3) {
            smallest = n2;
        } else {
            smallest = n3;
        }

        System.out.println("Smallest number is: " + smallest);

        if (n3 == smallest) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }
}
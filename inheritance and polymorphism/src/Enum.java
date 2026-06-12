// Sidhartha Kohar 116234

public class Enum
enum OrderStatus {  2 usages
    PENDING,  no usages
    SHIPPED,  1 usage
    DELIVERED  no usages
}

public class Order {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.SHIPPED;
        System.out.println(status);
    }
}

import java.sql.SQLOutput;

public class SiddClass {

    //Great method
    void greet() {
        System.out.println("Hello");
        System.out.println("How do you do?");

    }

    static void main(String[] args) {

        //Creating object of Main class
        SiddClass obj = new SiddClass();

        //calling great method
        obj.greet();

        //Running another code
        System.out.println("Between two method call");

        //calling greet() again
        obj.greet();

    }
}

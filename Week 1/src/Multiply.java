public class Multiply {
    void MultiplyNumber (int n1, int n2) {


        int result = n1 * n2;
        System.out.println(result);
    }

    static void main(String[] args) {

        //creating object of Cube Class
        Multiply obj =new Multiply ();

        obj.MultiplyNumber(2, 4);

    }
}

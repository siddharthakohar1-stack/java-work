public class Cube {
    void findCube (int number) {

        int result = number * number * number;
        System.out.println(result);
    }

    static void main(String[] args) {

        //creating object of Cube Class
        Cube obj =new Cube();

        obj.findCube(12);

    }
}

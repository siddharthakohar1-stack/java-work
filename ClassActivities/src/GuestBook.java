import java.io.FileWriter;
public class GuestBook {
    static void main(String[] args) {
        String visitorName = "ram\n";

        try{
            FileWriter Writer = new FileWriter("guestbook.txt", true);
            Writer.write("jhon doe");
            System.out.println("Vsitor added to guestbook file");
            Writer.close();
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}

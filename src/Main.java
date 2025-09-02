import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        MagicBox<String> stringMagicBox= new MagicBox<>();
        stringMagicBox.store("Aysu");
        System.out.println(stringMagicBox.retrieve());

        MagicBox<Integer> integerMagicBoxMagicBox = new MagicBox();
        integerMagicBoxMagicBox.store(25);
        System.out.println(integerMagicBoxMagicBox.retrieve());
//        integerMagicBoxMagicBox.store(true);

       // NumberTool<String> stringNumberTool = new NumberTool<>;
        // String duzgun olmayacaq cunki, NumberTool - classi upper bounded number kimi yaradilib


    }
}
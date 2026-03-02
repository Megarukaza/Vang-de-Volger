import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Spel vangDeVolger = new Spel();

        vangDeVolger.start(input);
        vangDeVolger.genereerSpel();
    }
}
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Timer;

public class Main {

    public static void main(String[] args) {
        vangDeVolger();
    }

    public static void vangDeVolger() {
        Scanner input = new Scanner(System.in);
        Spel vangDeVolger = new Spel();
        vangDeVolger.start(input);
        vangDeVolger.genereerSpel();

        Speelveld veld = new Speelveld(vangDeVolger.getSpelboord().getAlleVakjes(), vangDeVolger.getSpeelboord_grote());
        Speelscherm scherm = new Speelscherm(veld);

        while (vangDeVolger.getIsBezig()) {
            for (Vakje v : vangDeVolger.getSpelboord().getAlleVakjes()) {
                v.updateWeergave();
            }
            veld.repaint();
            scherm.repaint();

            vangDeVolger.getSpeler().beweegSpeler();
            vangDeVolger.getVolger().beweegRandom();
        }
    }
}


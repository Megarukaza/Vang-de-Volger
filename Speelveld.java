import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Speelveld extends JPanel {

    private final int OFFSET_BOVEN = 50; //50//
    private final int OFFSET_LINKS = 20; //20//
    private final int ICOON_GROOTTE = 32;
    private int boordGrootte;

    public Speelveld(ArrayList<Vakje> alleVakjes, int boordGrootte) {
        this.setLayout(null);
        this.boordGrootte =  boordGrootte;
        maakBord(alleVakjes);
        this.setSize(boordGrootte*ICOON_GROOTTE + OFFSET_LINKS, boordGrootte * ICOON_GROOTTE + OFFSET_BOVEN);
        this.setBackground(Color.GRAY);
    }


    private void maakBord (ArrayList<Vakje> alleVakjes) {
        for (Vakje v : alleVakjes) {
            int xPos = (v.getX() * ICOON_GROOTTE) + OFFSET_LINKS;
            int yPos = (v.getY() * ICOON_GROOTTE) + OFFSET_BOVEN;

            v.setBounds(xPos, yPos, ICOON_GROOTTE, ICOON_GROOTTE);
            v.updateWeergave();
            this.add(v);
        }

    }

}

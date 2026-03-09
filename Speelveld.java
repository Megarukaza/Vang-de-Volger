import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Speelveld extends JPanel {

    private final int OFFSET_BOVEN = 50;
    private final int OFFSET_LINKS = 20;
    private final int ICOON_GROOTTE = 32;
    private int boordGrootte;

    public Speelveld(ArrayList<Vakje> alleVakjes, int boordGrootte) {
        this.setLayout(null);
        this.setBackground(Color.GRAY);
        this.boordGrootte = boordGrootte;

        int breedte = (boordGrootte * ICOON_GROOTTE) + OFFSET_LINKS * 2;
        int hoogte = (boordGrootte * ICOON_GROOTTE) + OFFSET_BOVEN + 20;
        this.setSize(breedte, hoogte);

        maakBord(alleVakjes);
    }

    private void maakBord(ArrayList<Vakje> alleVakjes) {
        for (Vakje v : alleVakjes) {
            int xPos = (v.getX() * ICOON_GROOTTE) + OFFSET_LINKS;
            int yPos = (v.getY() * ICOON_GROOTTE) + OFFSET_BOVEN;

            // Use setLocation and setSize separately
            v.setLocation(xPos, yPos);
            v.setSize(ICOON_GROOTTE, ICOON_GROOTTE);

            v.setVisible(true);
            v.setOpaque(true);
            v.setBackground(Color.RED);

            this.add(v);
        }

        this.revalidate();
        this.repaint();

        System.out.println("Components: " + this.getComponentCount());
    }

    @Override
    public Dimension getPreferredSize() {
        int breedte = (boordGrootte * ICOON_GROOTTE) + OFFSET_LINKS * 2;
        int hoogte = (boordGrootte * ICOON_GROOTTE) + OFFSET_BOVEN + 20;
        return new Dimension(breedte, hoogte);
    }

}

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class Vakje extends JLabel {

    private int x, y;
    private SpelElement bezetter;
    private boolean isGereserveerd = false;

    public enum Richting {
        NOORD, OOST, ZUID, WEST
    }

    private Map<Richting, Vakje> buren = new HashMap<>();

    public Vakje(int x, int y) {
        this.x = x;
        this.y = y;

        this.setIcon(new ImageIcon("leegIcoon.png"));
        this.setSize(32,32);
    }

    public void setBuur(Richting richting,  Vakje buur) {
        if (richting != null &&  buur != null) {
            buren.put(richting, buur);
        }
    }

    public Vakje getBuur (Richting richting) {
        return buren.get(richting);
    }

    public int getX () { return x; }
    public int getY () { return y; }

    public void setX (int x) { this.x = x; }
    public void setY (int y) { this.y = y; }


    public void setBezetter (SpelElement nieuweBezetter) {
        if (this.bezetter == nieuweBezetter) {
            return;
        }
        this.bezetter = nieuweBezetter;

        if (nieuweBezetter != null) {
            nieuweBezetter.setVakje(this);
        }
    }

    public SpelElement getBezetter () {
        return bezetter;
    }

    public void reserveer() {
            this.isGereserveerd = true;
    }

    public void removeReserveer() {
        this.isGereserveerd = false;
    }

    public boolean getReserveer() {
        return isGereserveerd;
    }

    public void updateWeergave () {
//        this.setText(Spelboord.getSymbool(this));
//        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        SpelElement b = this.bezetter;

        if (b == null) {
            this.setIcon (Afbeeldingen.LEEG);
        } else if (b instanceof Speler) {
            this.setIcon (Afbeeldingen.SPELER);
        } else if (b instanceof Volger) {
            this.setIcon (Afbeeldingen.VOLGER);
        } else if (b instanceof  Doos) {
            this.setIcon (Afbeeldingen.DOOS);
        } else if (b instanceof Steen) {
            this.setIcon (Afbeeldingen.STEEN);
        }

    }
}

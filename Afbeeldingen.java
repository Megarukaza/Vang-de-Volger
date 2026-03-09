import javax.swing.*;
import java.awt.Image;

public class Afbeeldingen {
    public static final ImageIcon SPELER = laadEnSchaal ("C:\\Users\\maasv\\IdeaProjects\\Vang de volger\\img\\spelerIcoon.png");
    public static final ImageIcon VOLGER = laadEnSchaal ("C:\\Users\\maasv\\IdeaProjects\\Vang de volger\\img\\volgerIcoon.png");
    public static final ImageIcon DOOS = laadEnSchaal ("C:\\Users\\maasv\\IdeaProjects\\Vang de volger\\img\\doosIcoon.png");
    public static final ImageIcon STEEN = laadEnSchaal ("C:\\Users\\maasv\\IdeaProjects\\Vang de volger\\img\\steenIcoon.png");
    public static final ImageIcon LEEG = laadEnSchaal ("C:\\Users\\maasv\\IdeaProjects\\Vang de volger\\img\\leegIcoon.png");

    private static ImageIcon laadEnSchaal (String pad) {
        ImageIcon icoon = new ImageIcon (pad);

        if  (icoon.getIconWidth () == -1) {
            System.out.println("Kan afbeelding niet vinden");
        }

        Image img = icoon.getImage ().getScaledInstance ( 32, 32, Image.SCALE_SMOOTH );
        return new ImageIcon (img);
    }
}

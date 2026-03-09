import javax.swing.JFrame;

public class Speelscherm extends JFrame {

    public Speelscherm (Speelveld veld) {
        this.setTitle("Vang de volger");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.add(veld);
        this.setSize(veld.getPreferredSize());
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.repaint();
        this.setVisible(true);
    }

}

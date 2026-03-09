import javax.swing.JFrame;

public class Speelscherm extends JFrame {

    public Speelscherm (Speelveld veld) {
        this.setTitle("Vang de volger");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.add(veld);

        System.out.println("Preferred size: " + veld.getPreferredSize());
        System.out.println("Panel size: " + veld.getSize());

        this.setSize(veld.getPreferredSize());
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        this.getContentPane().setPreferredSize(veld.getPreferredSize());

        this.repaint();
        this.setVisible(true);
    }

}

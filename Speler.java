import java.util.Scanner;

public class Speler extends BeweegbaarElement {

    public void duw (Vakje Richting) {
    }

    public void gaDood () {
    }

    public void beweegSpeler() {
        Scanner input = new Scanner(System.in);

        String inputToets; //Input van WSAD wordt hier opgeslagen//
        Vakje.Richting richting = null; //Hier kan de richting van een Hashmap opgeslagen worden//

        inputToets = input.nextLine().toLowerCase(); //Input van WSAD wordt naar kleine letters gezet voor makkelijkere check//

        //In de switch heeft elke letter van WSAD een richting waarde
        switch (inputToets) {
            case "w":
                richting = Vakje.Richting.NOORD;
                break;
            case "a":
                richting = Vakje.Richting.WEST;
                break;
            case "d":
                richting = Vakje.Richting.OOST;
                break;
            case "s":
                richting = Vakje.Richting.ZUID;
                break;
        }
        //
        //Als een richting is gegeven, zal de speler in die richting naar toe verplaatsen//
        if (richting != null) {
            verplaatsBeweegBaarElement(this, richting);
        } else {
            System.out.println("Der Richting wurde nicht gefunden!");
        }
    }
}

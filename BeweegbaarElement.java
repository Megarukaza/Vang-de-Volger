import java.util.Random;

public class BeweegbaarElement extends SpelElement{

    public static void verplaatsBeweegBaarElement (BeweegbaarElement element, Vakje.Richting richting) {
        //Error check: als een element of richting niet bestaat
        if (element == null || richting == null) {
            System.out.println(element + "kan niet bewegen");
            if (element == null) {
                System.out.println("element is null");
            } else if (richting == null) {
                System.out.println("richting is null");
            }
            //
            return;
        }

        Vakje huidigVakje = element.getVakje(); //Sla het huidige vakje van het verplaatsbare element op//
        Vakje bestemming = huidigVakje.getBuur(richting);//Sla het bestemmings vakje op//

        if (bestemming != null && bestemming.getBezetter() == null) { //Als de bestemming bestaat en er is geen bezetter op het vakje//
            element.verplaats(bestemming); //Dan zal het verplaatsbare element naar de bestemming gaan//
        }
    }


    public void verplaats (Vakje nieuweBestemming) {

        if (nieuweBestemming != null) {

            Vakje oudVakje = this.getVakje();

            if (oudVakje != null) {
                oudVakje.setBezetter(null);
            }

            this.setVakje(nieuweBestemming);
            nieuweBestemming.setBezetter(this);
        }
    }

    public void beweegRandom () {
        Random random = new Random();

        //Boolean als de volger geen zet maakt, er een nieuwe richting wordt gedobbeld
        boolean beweegbaarElementHeeftZetGedaan = false;
        while (!beweegbaarElementHeeftZetGedaan) {
            //

            int richtingNummer = random.nextInt(4); //Random getal gegooid tussen 0 en 3 voor de vier richtingen//

            Vakje.Richting richting = null;

            //In de switch heeft elk getal van Random een richting
            switch (richtingNummer) {
                case 0:
                    richting = Vakje.Richting.NOORD;
                    break;
                case 1:
                    richting = Vakje.Richting.OOST;
                    break;
                case 2:
                    richting = Vakje.Richting.ZUID;
                    break;
                case 3:
                    richting = Vakje.Richting.WEST;
                    break;
            }
            //

            Vakje buurVakje = this.getVakje().getBuur(richting); //Vakje waar de volger naartoe wilt bewegen wordt opgeslagen//
            //Als buurVakje bestaat en geen bezetter heeft,
            // wordt de volger die richting naar toe verplaatst, ook wordt de boolean op true
            // gezet om uit de while-loop te ontsnappen
            if (buurVakje != null && buurVakje.getBezetter() == null) {
                verplaatsBeweegBaarElement(this, richting);
                beweegbaarElementHeeftZetGedaan = true;
            }
            //
        }
    }
}

import java.util.ArrayList;
import java.util.Random;

public class Spelboord {
    private ArrayList<Vakje> alleVakjes;
    private Spel vangDeVolger;


    public Spelboord(Spel actueelSpel) {
        this.alleVakjes = new ArrayList<>();
        this.vangDeVolger = actueelSpel;
    }

    private void genereerBord() {

        //Maak de vakjes aan in twee loops: x en y//
        for (int y = 0; y < vangDeVolger.getSpeelboord_grote(); y++) {
            for (int x = 0; x < vangDeVolger.getSpeelboord_grote(); x++) {
                alleVakjes.add(new Vakje(x, y));
            }
        }
    }

    private void vakjesRitsen() {

        //Dubbele for-loop om de vakjes van het twee-dimensionaal boord aan elkaar te koppelen met een buur
        for (Vakje v1 : alleVakjes) {
            for (Vakje v2 : alleVakjes) {

                //Checkt of v2 één rechts zit van v1, en of ze op dezelfde Y rij zitten//
                if (v2.getX() == v1.getX() + 1 && v2.getY() == v1.getY()) {
                    v1.setBuur(Vakje.Richting.OOST, v2);
                    v2.setBuur(Vakje.Richting.WEST, v1);
                }
                //Check of v2 één boven v1 ligt, en of ze op dezelfde X rij zitten//
                if (v2.getY() == v1.getY() + 1 && v2.getX() == v1.getX()) {
                    v1.setBuur(Vakje.Richting.ZUID, v2);
                    v2.setBuur(Vakje.Richting.NOORD, v1);
                }
            }
        }
    }

    private void plaatsSpeler() {
        //Functie zoekt eerst het meest linkerbovenst vakje en zet het op startVakje, dan wordt op het vakje de speler als bezetter gezet en de speler op het vakje gezet//
        Vakje startVakje = alleVakjes.get(0);
        startVakje.setBezetter(vangDeVolger.getSpeler());
        vangDeVolger.getSpeler().setVakje(startVakje);
    }

    private void plaatsVolger() {
        //Functie zoekt eerst het meest rechtsonderste vakje en zet het op startVakje, dan wordt op het vakje de volger als bezetter gezet en de volger op het vakje gezet//
        Vakje startVakje = alleVakjes.get(alleVakjes.size() - 1);
        startVakje.setBezetter(vangDeVolger.getVolger());
        vangDeVolger.getVolger().setVakje(startVakje);
    }

    private void reserveerStartZones() {
        //Voor beiden de speler en volger worden drie vakje gereserveerd, het vakje waar ze op staan en de twee vakken aangrenzend naast hun
        Vakje startSpeler = alleVakjes.get(0);
        startSpeler.reserveer();

        if (startSpeler.getBuur(Vakje.Richting.OOST) != null) {
            startSpeler.getBuur(Vakje.Richting.OOST).reserveer();
        }
        if (startSpeler.getBuur(Vakje.Richting.ZUID) != null) {
            startSpeler.getBuur(Vakje.Richting.ZUID).reserveer();
        }

        Vakje startVolger = alleVakjes.get(alleVakjes.size() - 1);
        startVolger.reserveer();
        if (startVolger.getBuur(Vakje.Richting.NOORD) != null) {
            startVolger.getBuur(Vakje.Richting.NOORD).reserveer();
        }
        if (startVolger.getBuur(Vakje.Richting.WEST) != null) {
            startVolger.getBuur(Vakje.Richting.WEST).reserveer();
        }
        //
    }

    private void plaatsDozen() {
        //Als vakje niet gereserveerd is, en het random getal kleiner is de doos spawn kans, dan zal er een nieuwe doos aangemaakt worden en op het vakje het nieuwe object gezet worden//
        Random random = new Random();
        for (Vakje v : alleVakjes) {
            if (!v.getReserveer()) {
                int randomGetal = random.nextInt(100);
                if (randomGetal < vangDeVolger.kansDoos) {
                    Doos nieuweDoos = new Doos();
                    v.setBezetter(nieuweDoos);
                    nieuweDoos.setVakje(v);
                }
            }
        }
    }

    private void plaatsStenen () {
        //Als vakje niet gereserveerd is, en het random getal kleiner is de steen spawn kans, dan zal er een nieuwe steen aangemaakt worden en op het vakje het nieuwe object gezet worden//
        Random random = new Random();
        for (Vakje v : alleVakjes) {
            if (!v.getReserveer()) {
                int randomGetal =  random.nextInt(100);
                if (randomGetal < vangDeVolger.KansSteen) {
                    Steen nieuweSteen = new Steen();
                    v.setBezetter(nieuweSteen);
                    nieuweSteen.setVakje(v);
                }
            }
        }
    }

    public void genereerSpel() {
        genereerBord();
        vakjesRitsen();

        plaatsSpeler();
        plaatsVolger();

        reserveerStartZones();
        plaatsDozen();
        plaatsStenen();

        removeAllReserveer();
    }

    public static String getSymbool (Vakje vakje) {
        //Elk vakje krijgt zijn eigen symbool, een vakje zonder bezetter krijg een lege punt//
        SpelElement x = vakje.getBezetter();
        if (x == null) return ". ";

        if (x instanceof Speler) return "P ";
        if (x instanceof Volger) return "V ";
        if (x instanceof Steen) return "S ";
        if (x instanceof Doos) return "D ";
        if (x instanceof PowerUP) return "? ";
        return " ";
    }

    public void toonBoord () {
        int teller = 0;
        //Print de arrayList uit//
        for (Vakje v : alleVakjes) {
            System.out.print(getSymbool(v));
            teller++;
            //Als aantalvakjes % rij null is, wordt een lijn overgeslagen//
            if (teller % vangDeVolger.getSpeelboord_grote() == 0) {
                System.out.println();
            }
        }
    }

    public void removeAllReserveer () {
        for (Vakje v : alleVakjes) {
            v.removeReserveer();
        }
    }

    public ArrayList<Vakje> getAlleVakjes() {
        return alleVakjes;
    }
}

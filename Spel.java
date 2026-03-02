import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Spel {

    private int speelboord_grote;
    private int moeilijkheidsgraad;

    private int kansDoos;
    private int KansSteen;
    public float volgerTickRate;

    private Boolean isBezig;

    private Thema actueelThema;
    private ArrayList<Vakje> alleVakjes;
    private ArrayList<Thema> alleThemas;


    public Spel() {
        this.alleVakjes = new ArrayList<>();
        this.alleThemas = new ArrayList<>();
        this.isBezig = false;
    }

    public void start(Scanner input) {
        this.isBezig = true;

        //Vraagt het speelboord formaat en de moeilijkheidsgraad
        Boolean formaatIsOk = false;
        while (formaatIsOk == false) {
            System.out.print("Voer het formaat van het speelboord in: ");
            speelboord_grote = input.nextInt();
            if (speelboord_grote < 5) {
                System.out.println("Het ingevoerde formaat is te klein");
                formaatIsOk = false;
            } else if (speelboord_grote > 20) {
                System.out.println("Het ingevoerde formaat is te groot");
                formaatIsOk = false;
            } else {
                formaatIsOk = true;
            }
        }

        Boolean moeilijkheidsgraadIsOk = false;
        while (moeilijkheidsgraadIsOk == false) {
            System.out.printf("Welke moeilijkheidsgraad wil je? \nMakkelijk = 0\nGemiddeld = 1\nMoeilijk = 2\n");
            moeilijkheidsgraad = input.nextInt();
            if (moeilijkheidsgraad < 0 || moeilijkheidsgraad > 2) {
                System.out.printf("Verkeerde moeilijkheidsgraad ingevoerd\n\n");
                moeilijkheidsgraadIsOk = false;
            } else {
                moeilijkheidsgraadIsOk = true;
            }
        }

        //Switch statement met de gegevens voor moeilijkheidsgraden
        switch (moeilijkheidsgraad) {
            case 0:
                kansDoos = 40;
                KansSteen = 2;
                volgerTickRate = 1.25F;
                break;
            case 1:
                kansDoos = 25;
                KansSteen = 5;
                volgerTickRate = 1.00F;
                break;
            case 2:
                kansDoos = 10;
                KansSteen = 10;
                volgerTickRate = 0.75F;
        }
    }

    public void stop() {
        this.isBezig = false;
    }

    private void vakjesRitsen() {

        //Dubbele for-loop om de vakjes van het twee-dimensionaal boord aan elkaar te koppelen met een buur
        for (Vakje v1 : alleVakjes) {
            for (Vakje v2 : alleVakjes) {

                //Checkt of v2 één rechts zit van v1, en of ze op dezelfde Y rij zitten//
                if (v2.getX() == v1.getX() + 1 && v2.getY() == v1.getY()) {
                    v1.setOost(v2);
                    v2.setWest(v1);
                }
                //Check of v2 één boven v1 ligt, en of ze op dezelfde X rij zitten//
                if (v2.getY() == v1.getY() + 1 && v2.getX() == v1.getX()) {
                    v1.setZuid(v2);
                    v2.setNoord(v1);
                }
            }
        }
    }

    private void plaatsSpeler() {
        //Functie zoekt eerst het meest linkerbovenst vakje en zet het op startVakje, dan wordt op het vakje de speler als bezetter gezet en de speler op het vakje gezet//
        Speler speler = new Speler();
        Vakje startVakje = alleVakjes.get(0);
        startVakje.setBezetter(speler);
        speler.huidigVakje = startVakje;
    }

    private void plaatsVolger() {
        //Functie zoekt eerst het meest rechtsonderste vakje en zet het op startVakje, dan wordt op het vakje de volger als bezetter gezet en de volger op het vakje gezet//
        Volger volger = new Volger();
        Vakje startVakje = alleVakjes.get(alleVakjes.size() - 1);
        startVakje.setBezetter(volger);
        volger.huidigVakje = startVakje;
    }

    private void reserveerStartZones() {
        //Voor beiden de speler en volger worden drie vakje gereserveerd, het vakje waar ze op staan en de twee vakken aangrenzend naast hun
        Vakje startSpeler = alleVakjes.get(0);
        startSpeler.reserveer();

        if (startSpeler.getOost() != null) {
            startSpeler.getOost().reserveer();
        }
        if (startSpeler.getZuid() != null) {
            startSpeler.getZuid().reserveer();
        }

        Vakje startVolger = alleVakjes.get(alleVakjes.size() - 1);
        startVolger.reserveer();
        if (startVolger.getNoord() != null) {
            startVolger.getNoord().reserveer();
        }
        if (startVolger.getWest() != null) {
            startVolger.getWest().reserveer();
        }
         //
    }

    private void plaatsDozen() {
        //Als vakje niet gereserveerd is, en het random getal kleiner is de doos spawn kans, dan zal er een nieuwe doos aangemaakt worden en op het vakje het nieuwe object gezet worden//
        Random random = new Random();
        for (Vakje v : alleVakjes) {
            if (!v.isGerserveerd()) {
                int randomGetal = random.nextInt(100);
                if (randomGetal < kansDoos) {
                    Doos nieuweDoos = new Doos();
                    v.setBezetter(nieuweDoos);
                }
            }
        }
    }

    private void plaatsStenen () {
        //Als vakje niet gereserveerd is, en het random getal kleiner is de steen spawn kans, dan zal er een nieuwe steen aangemaakt worden en op het vakje het nieuwe object gezet worden//
        Random random = new Random();
        for (Vakje v : alleVakjes) {
            if (!v.isGerserveerd()) {
                int randomGetal =  random.nextInt(100);
                if (randomGetal < KansSteen) {
                    Steen nieuweSteen =new Steen();
                    v.setBezetter(nieuweSteen);
                }
            }
        }
    }

    private void genereerBord() {
        //Maak de vakjes aan in twee loops: x en y//
        for (int x = 0; x < speelboord_grote; x++) {
            for (int y = 0; y < speelboord_grote; y++) {
                alleVakjes.add(new Vakje(x, y));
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
    }
}

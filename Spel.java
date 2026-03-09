import java.util.ArrayList;
import java.util.Scanner;

public class Spel {
    private Spelboord spelboord;
    private Speler deSpeler;
    private Volger deVolger;
    private Boolean isBezig;

    private int speelboord_grote;
    private int moeilijkheidsgraad;

    public int kansDoos;
    public int KansSteen;
    public float volgerTickRate;

    private ArrayList<Thema> alleThemas;

    public Spel() {
        this.deSpeler = new Speler();
        this.deVolger = new Volger();
        this.spelboord = new Spelboord(this);
        this.isBezig = false;
    }

    public void start(Scanner input) {
        this.isBezig = true;

        //Vraagt het speelboord formaat en de moeilijkheidsgraad, boord kan niet kleiner dan 5 en niet groter dan 20
        Boolean formaatIsOk = false;
        while (!formaatIsOk) {
            System.out.print("Voer het formaat van het speelboord in: ");
            speelboord_grote = 8;
//            input.nextLine();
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

        boolean moeilijkheidsgraadIsOk = false;
        while (!moeilijkheidsgraadIsOk) {
            System.out.print("Welke moeilijkheidsgraad wil je? \nMakkelijk = 0\nGemiddeld = 1\nMoeilijk = 2\n");
            moeilijkheidsgraad = 1;
//            input.nextLine();
            if (moeilijkheidsgraad < 0 || moeilijkheidsgraad > 2) {
                System.out.print("Verkeerde moeilijkheidsgraad ingevoerd\n\n");
            } else {
                moeilijkheidsgraadIsOk = true;
            }
            //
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
        //
    }

    public void stop() {
        this.isBezig = false;
    }

    public void genereerSpel() {
        spelboord.genereerSpel();
    }

    public void toonBoord () {
        spelboord.toonBoord();
    }

    public Boolean getIsBezig () {
        return isBezig;
    }

    public Volger getVolger () {
        return this.deVolger;
    }

    public Speler getSpeler () {
        return this.deSpeler;
    }

    public int getSpeelboord_grote () {
        return this.speelboord_grote;
    }

    public Spelboord getSpelboord () {
        return this.spelboord;
    }
}


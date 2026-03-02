public class Vakje {
    private int x, y;
    private Vakje noord, oost, zuid, west;
    private SpelElement bezetter;
    private Boolean isGererveerd;

    public Vakje(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Vakje getNoord() { return noord;}
    public Vakje getOost() { return oost;}
    public Vakje getZuid() { return zuid;}
    public Vakje getWest() { return west;}

    public void setOost (Vakje buurt) { this.oost = buurt;}
    public void setWest (Vakje buurt) { this.west = buurt;}
    public void setNoord (Vakje buurt) { this.noord = buurt;}
    public void setZuid (Vakje buurt) { this.zuid = buurt;}

    public int getX () { return x; }
    public int getY () { return y; }

    public boolean isToegangelijk (String richting) {
        return false;
    }

    public void setBezetter (SpelElement bezetter) {
        this.bezetter = bezetter;
    }

    public void reserveer() {
            this.isGererveerd = true;
    }

    public boolean isGerserveerd() {
        return isGererveerd;
    }
}

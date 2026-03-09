public class SpelElement {

    private Vakje huidigVakje;

    public Vakje getVakje () {
        return this.huidigVakje;
   }

    public void setVakje (Vakje nieuwVakje) {
        if (this.huidigVakje == nieuwVakje) {
            return;
        }
        this.huidigVakje = nieuwVakje;

        if (nieuwVakje != null) {
            nieuwVakje.setBezetter(this);
        }
    }
}

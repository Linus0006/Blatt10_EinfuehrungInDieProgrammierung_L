package h2;

public class Spielbrett {

    private Feld [][] brett;
    private int dim;

    //Getter und Setter:


    public void setBrett(Feld[][] brett) {
        this.brett = brett;
    }

    public void setDim(int dim) {
        this.dim = dim;
    }

    public Feld[][] getBrett() {
        return brett;
    }

    public int getDim() {
        return dim;
    }

    //Knostruktor:

    public Spielbrett(int dim){
        this.dim = dim;
        this.brett = new Feld[dim][dim];
    }
}

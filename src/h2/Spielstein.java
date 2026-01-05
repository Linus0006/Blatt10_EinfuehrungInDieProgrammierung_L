package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    Spielbrett brett;

    //Getter und Setter:


    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    public int getCurrentRow() {
        return currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    //Konstruktor:

    public Spielstein (Spielbrett brett, int indexRow, int indexCol){
        this.currentRow = indexRow;
        this.currentCol = indexCol;
        this.brett = brett;
    }

    //Methode(n):

    private boolean movesOut(){
        Feld currentField = brett.getBrett()[currentRow][currentCol];
        char direction = currentField.getDirection();

        switch (direction){  // mache so, dass Spielstein nicht über Spielbrettgröße hinaus agieren kann
            case 'U':
                return getCurrentRow() -1 < 0;
            case 'D':
                return getCurrentRow() +1 >= brett.getDim();
            case 'L':
                return getCurrentCol() -1 < 0;
            case 'R':
                return getCurrentCol() +1 >= brett.getDim();
            default:
                return false;
        }

    }

    public void go(int n){
        if ( n==0){
            return;
        }
        for (int i = 0; i<n ; i++){
            Feld currentField = brett.getBrett()[currentRow][currentCol];

            if (movesOut()){
                continue;
            }

            if (currentField.isBoese()){
                continue;
            }

            char direction = currentField.getDirection();

            switch (direction) {
                case 'U':
                    currentRow--;
                    break;
                case 'D':
                    currentRow++;
                    break;
                case 'L':
                    currentCol--;
                    break;
                case 'R':
                    currentCol++;
                    break;
            }
        }

    }
}

package h1;

public class Cell {
    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

    //Getter und Setter zu den Attributen:


    public void setIndexRow(int indexRow) {
        this.indexRow = indexRow;
    }

    public void setIndexCol(int indexCol) {
        this.indexCol = indexCol;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public void setNumLivingNeighbors(int numLivingNeighbors) {
        this.numLivingNeighbors = numLivingNeighbors;
    }

    public void setAliveNextGen(boolean aliveNextGen) {
        this.isAliveNextGen = aliveNextGen;
    }

    public int getIndexRow() {
        return indexRow;
    }

    public int getIndexCol() {
        return indexCol;
    }

    public boolean getAlive (){
        return alive;
    }

    public int getNumLivingNeighbors() {
        return numLivingNeighbors;
    }

    public boolean getIsAliveNextGen() {
        return isAliveNextGen;
    }

    //Konstruktoren:

    public Cell(int indexRow, int indexCol, boolean alive){
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
        this.numLivingNeighbors =0;
        this.isAliveNextGen = false;

    }
    public Cell(int indexRow, int indexCol){
        this(indexRow, indexCol, false);
    }

    public void countLivingNeighbors(Cell [][] gridArray){
        int zaehler = 0;

        for (int i = indexRow -1 ; i <= indexRow +1;i++){
            for (int j = indexCol -1; j <= indexCol +1; j++){

                if ( i == indexRow && j == indexCol){
                    continue;
                } else if (i>= 0 && i < gridArray.length && j >= 0 && j< gridArray[0].length) {

                    if (gridArray[i][j].getAlive()){
                        zaehler ++;

                    }

                }
            }
        }
        this.numLivingNeighbors = zaehler;
        decideNextStatus();
    }
    private void decideNextStatus(){
        if (alive && (numLivingNeighbors == 2 || numLivingNeighbors == 3)){
            isAliveNextGen = true;
        }
        else {
            isAliveNextGen = false;
        }
        if(!alive && numLivingNeighbors == 3){
            isAliveNextGen = true;
        }
        else {
            isAliveNextGen = false;
        }

    }


}

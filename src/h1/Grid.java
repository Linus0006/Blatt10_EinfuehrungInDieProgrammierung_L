package h1;

public class Grid {
    private Cell[][] gridArray;

    public void setGridArray (Cell[][] gridArray){
        this.gridArray = gridArray;
    }

    public Cell[][] getGridArray (){
        return this.gridArray;
    }

    public Grid(Cell[] cells, int gridRows, int gridCols){
        gridArray = new Cell[gridRows][gridCols];
        for (int i = 0; i < gridRows;i++){
            for (int j = 0; i< gridCols;j++){
                gridArray[i][j] = new Cell(i,j,false);
            }

        }
        for (Cell zelle : cells){
            int a = zelle.getIndexRow();
            int b = zelle.getIndexCol();

            if (a >= 0 && a < gridRows && b>= 0 && b < gridCols){
                gridArray[a][b].setAlive(true);
            }
        }

        for (int k=0 ; k < gridRows;k++){
            for ( int l = 0; l < gridCols;l++){
                gridArray[k][l].countLivingNeighbors(gridArray);
            }
        }
    }

    public void computeNextGen(){
        for (int i = 0; i< gridArray.length;i++){
            for (int j = 0 ; j < gridArray[0].length;i++){
                gridArray[i][j].countLivingNeighbors(gridArray);
            }
        }
        for (int i = 0; i< gridArray.length;i++){
            for (int j = 0 ; j < gridArray[0].length;i++){
                gridArray[i][j].setAlive(gridArray[i][j].getIsAliveNextGen());
            }
        }
    }

    public void computeGeneration(int n){
        int a = 0;
        while (a<n){
            computeNextGen();
            a++;
        }
    }
}

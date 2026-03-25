package com.minec;


public class Matrix {
    private final int rowMax;
    private final int colMax;
    private final int[][] matrix;

    public Matrix(int[][] array) {
        matrix = array; 
        rowMax = array.length;
        colMax = array[0].length;
    }
    //metodo per sommare due matrici
    public int[][] sum(Matrix m) {
        if(m.getRow() != getRow() || m.getCol() != getCol())
            throw new IllegalArgumentException();
        int[][] result = new int[getRow()][getCol()];
        for(int row = 0; row < rowMax; row++) {
            for(int col = 0; col < colMax; col++) {
                int valore = matrix[row][col] + m.getArray()[row][col];
                result[row][col] = valore;
            }
        }
        return result;
    }
    public int[][] sub(Matrix m) {
        if(m.getRow() != getRow() || m.getCol() != getCol())
            throw new IllegalArgumentException();
        int[][] result = new int[getRow()][getCol()];
        for(int row = 0; row < rowMax; row++) {
            for(int col = 0; col < colMax; col++) {
                int valore = matrix[row][col] - m.getArray()[row][col];
                result[row][col] = valore;
            }
        }
        return result;
    }
    public int[][] mXs(int scalare) {
        int[][] result = new int[getRow()][getCol()];
        for(int row = 0; row < getRow(); row++) {
            for(int col = 0; col < getCol(); col++) {
                int valore = matrix[row][col] * scalare;
                result[row][col] = valore;
            }
        }
        return result;
    } 
    public int[][] mXm(Matrix m) {
        if(getCol() != m.getRow())
            throw new IllegalArgumentException();
        int[][] result = new int[getRow()][m.getCol()];
        for(int row = 0; row < getRow(); row++) {
            for(int col = 0; col < m.getCol(); col++) {
                int valore = calcElement(this, m, row, col);
                result[row][col] = valore;
            }
        }
        return result;
    }
    public int[][] trasponi() {
        int[][] result = new int[colMax][rowMax];
        for(int row = 0; row < rowMax; row++) {
            for(int col = 0; col < colMax; col++) {
                int valore = matrix[row][col];
                result[col][row] = valore;
            }
        }
        return result;
    }
    public int calcElement(Matrix a, Matrix b, int row, int col) {
        int valore = 0;
        for(int i = 0; i < a.getCol(); i++) {
            valore += a.getArray()[row][i] * b.getArray()[i][col];
        }
        return valore;
    }
    @Override
    public String toString() {
        String result = "";
        for(int rows = 0; rows < rowMax; rows++) {
            String close1 = "|";
            String close2 = "";
            String space = " ";
            for(int col = 0; col < colMax; col++) {
                if(col == colMax - 1) {
                    close2 = "|";
                    space = "";
                }
                result += close1 + matrix[rows][col] + space + close2;
                close1 = "";
            }
            result += "\n";
        }
        return result;
    }
    public int[][] getArray() {
        return matrix;
    }
    public int getRow() {
        return rowMax;
    }
    public int getCol() {
        return colMax;
    }
}

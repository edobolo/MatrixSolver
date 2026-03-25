package com.minec;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;

import javax.swing.JPanel;
import javax.swing.JTextField;

public class MatrixPanel extends JPanel{
    private int width = 150;
    private int height = 150;
    private int col = 3;
    private int row = 3;
    JTextField[][] m = new JTextField[row][col];

    public MatrixPanel(int row, int col) {
        this.setPreferredSize(new Dimension(width, height));
        this.setLayout(new GridLayout(row, col,2,2));
        initiateMatrix(row, col, m);
        this.row = row;
        this.col = col;
    }
    final public void initiateMatrix(int row, int col, JTextField[][] f) {
        this.removeAll();
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                f[i][j] = new JTextField();
                f[i][j].setHorizontalAlignment(JTextField.CENTER);
                f[i][j].setFont(new Font("Arial", Font.BOLD, 20));
                this.add(f[i][j]);
            }
        }
        this.revalidate();
        this.repaint();
    }
    public Object[][] getMatrixValues() {
        Object[][] values = new Object[row][col];
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                String stringValue = m[i][j].getText();
                if(stringValue == null || stringValue.trim().isEmpty()) {
                    values[i][j] = null;
                    m[i][j].setText("0");
                }
                else {
                    values[i][j] = stringValue.trim();
                }
            }
        }
        return values; 
    }
    public void setMatrixValuesResult(int[][] values) {
        this.removeAll();
        this.row = values.length;
        this.col = values[0].length;
        this.m = new JTextField[row][col];
        this.setLayout(new GridLayout(row, col, 2, 2));
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                m[i][j] = new JTextField(String.valueOf(values[i][j]));
                m[i][j].setHorizontalAlignment(JTextField.CENTER);
                m[i][j].setFont(new Font("Arial", Font.BOLD, 20));
                m[i][j].setEditable(false);
                m[i][j].setBackground(java.awt.Color.WHITE);
                this.add(m[i][j]);
            }
        }
        this.revalidate();
        this.repaint();
    }
    public void setMatrixValuesMatrix(int[][] values) {
        this.removeAll();
        this.row = values.length;
        this.col = values[0].length;
        this.m = new JTextField[row][col];
        this.setLayout(new GridLayout(row, col, 2, 2));
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                m[i][j] = new JTextField(String.valueOf(values[i][j]));
                m[i][j].setHorizontalAlignment(JTextField.CENTER);
                m[i][j].setFont(new Font("Arial", Font.BOLD, 20));
                m[i][j].setBackground(java.awt.Color.WHITE);
                this.add(m[i][j]);
            }
        }
        this.revalidate();
        this.repaint();
    }
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
    public JTextField[][] addRow() {
        if (row >= 6) return m;
        this.removeAll();
        int newRow = row + 1;
        JTextField[][] newField = new JTextField[newRow][col];
        this.setLayout(new GridLayout(newRow, col, 2, 2));
        for(int i = 0; i < newRow; i++) {
            for(int j = 0; j < col; j++) {
                if(i < row) {
                    newField[i][j] = m[i][j]; // Mantieni i vecchi
                } else {
                    newField[i][j] = new JTextField(); // Crea la nuova riga
                    newField[i][j].setHorizontalAlignment(JTextField.CENTER);
                    newField[i][j].setFont(new Font("Arial", Font.BOLD, 20));
                }
                this.add(newField[i][j]);
            }
        }
        this.m = newField;
        this.row = newRow;
        this.revalidate();
        this.repaint();
        return newField;
    }
    public JTextField[][] addCol() {
        if (col >= 6) return m;
        this.removeAll();
        int newCol = col + 1;
        JTextField[][] newField = new JTextField[row][newCol];
        this.setLayout(new GridLayout(row, newCol, 2, 2));
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < newCol; j++) {
                if(j < col) {
                    newField[i][j] = m[i][j];
                } else {
                    newField[i][j] = new JTextField(); // Crea la nuova colonna
                    newField[i][j].setHorizontalAlignment(JTextField.CENTER);
                    newField[i][j].setFont(new Font("Arial", Font.BOLD, 20));
                }
                this.add(newField[i][j]);
            }
        }
        this.m = newField;
        this.col = newCol;
        this.revalidate();
        this.repaint();
        return newField;
    }
    public JTextField[][] removeRow() {
        if (row <= 1) return m;
        this.removeAll();
        int newRow = row - 1;
        JTextField[][] newField = new JTextField[newRow][col];
        this.setLayout(new GridLayout(newRow, col, 2, 2));
        for(int i = 0; i < newRow; i++) {
            for(int j = 0; j < col; j++) {
                newField[i][j] = m[i][j];
                this.add(newField[i][j]);
            }
        }
        this.m = newField;
        this.row = newRow;
        this.revalidate();
        this.repaint();
        return newField;
    }
    public JTextField[][] removeCol() {
        if (col <= 1) return m;
        this.removeAll();
        int newCol = col - 1;
        JTextField[][] newField = new JTextField[row][newCol];
        this.setLayout(new GridLayout(row, newCol, 2, 2));
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < newCol; j++) {
                newField[i][j] = m[i][j];
                this.add(newField[i][j]);
            }
        }
        this.m = newField;
        this.col = newCol;
        this.revalidate();
        this.repaint();
        return newField;
    }
    public int getCol() {
        return col;
    }
    public int getRow() {
        return row;
    }
    public void setRow(int newRow) {
        this.row = newRow;
    }
    public void setCol(int newCol) {
        this.col = newCol;
    }
    public void setWidth(int newWidth) {
        this.width = newWidth;
    }
    public void setHeight(int newHeight) {
        this.height = newHeight;
    }
    public JTextField[][] getTextField() {
        return m;
    }
}
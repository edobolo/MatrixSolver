package com.minec;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BasePanel extends JPanel{
    private final int width = 800;
    private final int height = 700;
    MatrixPanel m1 = new MatrixPanel(3, 3);
    MatrixPanel m2 = new MatrixPanel(3, 3);
    MatrixPanel result = new MatrixPanel(3,3);

    public BasePanel() {
        this.setPreferredSize(new Dimension(width, height));
        this.setLayout(null);
        componentsLoad();
    }

    final public void componentsLoad() {
        m1.setBounds(150, 100, m1.getWidth(), m1.getHeight());
        m2.setBounds(500, 100, m2.getWidth(),m2.getHeight());
        result.setBounds(320, 500, 150, 150);
        result.setBackground(Color.WHITE);
        this.add(m1);
        this.add(m2);
        this.add(result);
        //pannelli
        JPanel butPlusRowA1 = new JPanel();
        JPanel butPlusColA1 = new JPanel();
        JPanel butPlusRowA2 = new JPanel();
        JPanel butPlusColA2 = new JPanel();
        JPanel butSubRowR1 = new JPanel();
        JPanel butSubColR1 = new JPanel();
        JPanel butSubRowR2 = new JPanel();
        JPanel butSubColR2 = new JPanel();
        JPanel but5 = new JPanel();
        JPanel but6 = new JPanel();
        JPanel but7 = new JPanel();
        JPanel but8 = new JPanel();
        JPanel but9 = new JPanel();
        JPanel t1 = new JPanel();
        JPanel t2 = new JPanel();
        //programmo i button
        JButton plusRow1 = new JButton("+");
        plusRow1.addActionListener(e -> {
            m1.addRow();
        });
        JButton plusCol1 = new JButton("+");
        plusCol1.addActionListener(e -> {
            m1.addCol();
        });
        JButton subRow1 = new JButton("-");
        subRow1.addActionListener(e -> {
            m1.removeRow();
        });
        JButton subCol1 = new JButton("-");
        subCol1.addActionListener(e -> {
            m1.removeCol();
        });
        JButton plusRow2 = new JButton("+");
        plusRow2.addActionListener(e -> {
            m2.addRow();
        });
        JButton plusCol2 = new JButton("+");
        plusCol2.addActionListener(e -> {
            m2.addCol();
        });
        JButton subRow2 = new JButton("-");
        subRow2.addActionListener(e -> {
            m2.removeRow();
        });
        JButton subCol2 = new JButton("-");
        subCol2.addActionListener(e -> {
            m2.removeCol();
        });
        JButton sum = new JButton("Somma");
        sum.addActionListener(e -> {
            sum();
        });
        JButton sub = new JButton("Sottrazione");
        sub.addActionListener(e -> {
            sub();
        });
        JButton mul = new JButton("Moltiplicazione");
         mul.addActionListener(e -> {
            multiply();
        });
        JButton traR = new JButton("Trasposizione");
        traR.addActionListener(e -> {
            trasponiR();
        });
        JButton change = new JButton("Scambia");
        change.addActionListener(e -> {
            change();
        });
        JButton tra1 = new JButton("Trasponi");
        tra1.addActionListener(e -> {
            trasponiM(m1);
        });
        JButton tra2 = new JButton("Trasponi");
        tra2.addActionListener(e -> {
            trasponiM(m2);
        });
        //aggiungo i bottoni ai panel
        butPlusRowA1.add(plusRow1);
        butPlusColA1.add(plusCol1); 
        butPlusRowA2.add(plusRow2);
        butPlusColA2.add(plusCol2);
        butSubRowR1.add(subRow1);
        butSubColR1.add(subCol1);
        butSubRowR2.add(subRow2);
        butSubColR2.add(subCol2);
        but5.add(sum);
        but6.add(sub);
        but7.add(mul);
        but8.add(traR);
        but9.add(change);
        t1.add(tra1);
        t2.add(tra2);
        //aggiungo i panel alla base panel
        this.add(butPlusRowA1);
        this.add(butPlusColA1);
        this.add(butPlusRowA2);
        this.add(butPlusColA2);
        this.add(butSubRowR1);
        this.add(butSubColR1);
        this.add(butSubRowR2);
        this.add(butSubColR2);
        this.add(but5);
        this.add(but6);
        this.add(but7);
        this.add(but8);
        this.add(but9);
        this.add(t1);
        this.add(t2);
        //button per aumentare colonne
        butPlusColA1.setBounds(150, 250, 45, 45);
        butSubColR1.setBounds(255, 250, 45, 45);
        butPlusColA2.setBounds(500, 250, 45, 45);
        butSubColR2.setBounds(605, 250, 45, 45);
        //button per aumentare righe
        butPlusRowA1.setBounds(100, 100, 45, 45);
        butSubRowR1.setBounds(100, 205, 45, 45);
        butPlusRowA2.setBounds(650, 100, 45, 45);
        butSubRowR2.setBounds(650, 205, 45, 45);
        //button per operazioni
        but5.setBounds(350, 300, 90, 40);
        but6.setBounds(345, 340, 100, 40);
        but7.setBounds(332, 380, 130, 40);
        but8.setBounds(332, 420, 130, 40);
        but9.setBounds(350, 160, 100, 40);
        t1.setBounds(170, 300, 100, 40);
        t2.setBounds(530, 300, 100, 40);
        //imposto le scritte JLabel
        JLabel matrice1 = new JLabel("Matrice 1");
        JLabel matrice2 = new JLabel("Matrice 2");
        JLabel title = new JLabel("Matrix Solver");
        matrice1.setFont(new Font("Arial", Font.BOLD, 20));
        matrice2.setFont(new Font("Arial", Font.BOLD, 20));
        title.setFont(new Font("Arial", Font.BOLD, 30));
        this.add(matrice1);
        this.add(matrice2);
        this.add(title);
        matrice1.setBounds(180, 70, 100, 20);
        matrice2.setBounds(530, 70, 100, 20);
        title.setBounds(300, 10, 200, 60);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    }

    public int[][] convert(Object[][] obj) {
        int[][] valori = new int[obj.length][obj[0].length];
        try {
            for(int i = 0; i < obj.length; i++) {
                for(int j = 0; j < obj[0].length; j++) {
                    if(obj[i][j] == null)
                        valori[i][j] = 0;
                    else 
                        valori[i][j] = (Integer) obj[i][j];
                }
            }
        } catch (ClassCastException e) {
        }
        return valori;
    }
    public void buildResult(int[][] m) {
        result.setBounds(320, 500, 150, 150);
        result.setMatrixValuesResult(m);
    }
    public void sum() {
        //per ogni matrice leggo i valori e converto l'array di ogg.
        // in un array di int
        Object[][] obj1 = m1.getMatrixValues();
        int[][] valori1 = convert(obj1);
        Object[][] obj2 = m2.getMatrixValues();
        int[][] valori2 = convert(obj2);
        // creo le due matrici
        Matrix matrix1 = new Matrix(valori1);
        Matrix matrix2 = new Matrix(valori2);
        int[][] resultArray;
        try {
            resultArray = matrix1.sum(matrix2);
            buildResult(resultArray);
        } catch (IllegalArgumentException e1) {
            System.out.println("Somma non possibile tra matrici di dimensione diversa");
        }
    }
    public void sub() {
        //per ogni matrice leggo i valori e converto l'array di ogg.
        // in un array di int
        Object[][] obj1 = m1.getMatrixValues();
        int[][] valori1 = convert(obj1);
        Object[][] obj2 = m2.getMatrixValues();
        int[][] valori2 = convert(obj2);
        // creo le due matrici
        Matrix matrix1 = new Matrix(valori1);
        Matrix matrix2 = new Matrix(valori2);
        int[][] resultArray;
        try {
            resultArray = matrix1.sub(matrix2);
            buildResult(resultArray);
        } catch (IllegalArgumentException e1) {
            System.out.println("Sottrazione non possibile tra matrici di dimensione diversa");
        }
    }
    public void multiply() {
        //per ogni matrice leggo i valori e converto l'array di ogg.
        // in un array di int
        Object[][] obj1 = m1.getMatrixValues();
        int[][] valori1 = convert(obj1);
        Object[][] obj2 = m2.getMatrixValues();
        int[][] valori2 = convert(obj2);
        // creo le due matrici
        Matrix matrix1 = new Matrix(valori1);
        Matrix matrix2 = new Matrix(valori2);
        int[][] resultArray;
        try {
            resultArray = matrix1.mXm(matrix2);
            buildResult(resultArray);
        } catch (IllegalArgumentException e1) {
            System.out.println("Moltiplicazione non possibile tra matrici incompatibili");
        }
    }
    public void trasponiR() {
        Object[][] obj1 = result.getMatrixValues();
        int[][] valori1 = convert(obj1);
        Matrix matrix1 = new Matrix(valori1);
        int[][] resultArray;
        try {
            resultArray = matrix1.trasponi();
            buildResult(resultArray);
        } catch (IllegalArgumentException e1) {
            System.out.println("Trasposizione non possibile");
        }
    }
    public void trasponiM(MatrixPanel m) {
        Object[][] obj1 = m.getMatrixValues();
        int[][] valori1 = convert(obj1);
        Matrix matrix1 = new Matrix(valori1);
        int[][] resultArray;
        resultArray = matrix1.trasponi();
        m.setMatrixValuesMatrix(resultArray);
    }
    public void change() {
        MatrixPanel temp = m1;
        m1 = m2;
        m2 = temp;
        m1.setBounds(150, 100, m1.getWidth(), m1.getHeight());
        m2.setBounds(500, 100, m2.getWidth(), m2.getHeight());
        this.revalidate();
        this.repaint();
        System.out.println("Matrici scambiate");
    }
}

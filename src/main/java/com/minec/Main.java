package com.minec;

import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class Main 
{
    public static void main( String[] args )
    {
        JFrame frame = new JFrame("Matrix Solver - edobolo");
        try {
        // Cerca l'immagine dentro il JAR
        URL iconUrl = Main.class.getResource("res/iconOriginal.png");
        if (iconUrl != null) {
            ImageIcon icon = new ImageIcon(iconUrl);
            frame.setIconImage(icon.getImage());
        } else {
            System.err.println("Errore: Immagine dell'icona non trovata nel pacchetto resources.");
        }
        } catch (Exception e) {
            System.err.println("Errore durante il caricamento dell'icona: " + e.getMessage());
        }
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        BasePanel bp = new BasePanel();
        frame.add(bp);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

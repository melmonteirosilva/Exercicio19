/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.exercicio19;

import javax.swing.JOptionPane;

/**
 *
 * @author Luiz
 */
public class Exercicio19 {

    public static void main(String[] args) {
        int n;
        String frase;

        n = Integer.parseInt(JOptionPane.showInputDialog("Digite o número de vezes:"));
        frase = JOptionPane.showInputDialog("Digite a frase");

        for (int i = 0; i < n; i++) {
            JOptionPane.showMessageDialog(null, "frase: " + frase);
        }

    }
}

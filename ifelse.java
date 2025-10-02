/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package alproo1;
import java.util.Scanner;
import java.io.IOException;

import javax.swing.JOptionPane;
/**
 *
 * @author ASUS
 */
public class ifelse {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException{
        // TODO code application logic here
        
//        Scanner input = new Scanner(System.in);
//        
//        int nilai = input.nextInt();
//        if (nilai > 100 || nilai < 0) {
//            System.out.println("Nilai tidak valid!");
//        } else if (nilai >= 90) {
//            System.out.println("Nilai A");
//        } else if (nilai >= 75) {
//            System.out.println("Nilai B");
//        } else if (nilai >= 60) {
//            System.out.println("Nilai C");
//        } else {
//            System.out.println("Nilai D");
        
        String nilaistr = JOptionPane.showInputDialog("Masukkan angka: ");
        int nilai = Integer.parseInt(nilaistr);
        
        if (nilai > 100 || nilai < 0) {
            JOptionPane.showMessageDialog(null, "Nilai tidak valid!");
        } else if (nilai >= 90) {
            JOptionPane.showMessageDialog(null, "Nilai A");
        } else if (nilai >= 75) {
            JOptionPane.showMessageDialog(null, "Nilai B");
        } else if (nilai >= 60) {
            JOptionPane.showMessageDialog(null, "Nilai C");
        } else {
            JOptionPane.showMessageDialog(null, "Nilai D");
        }
  
    }
    
}

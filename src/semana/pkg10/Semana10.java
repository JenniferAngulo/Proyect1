/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana.pkg10;

import javax.swing.JOptionPane;



/**
 *
 * @author Usuario
 */
public class Semana10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opcion;
        
        do {   
            opcion = Integer.parseInt(JOptionPane.showInputDialog("===MENU PRINCIPAL ==="+
                    "\n1. Formulario 1"+
                    "\n2. Formulario 2"+
                    "\n3. salir"+
                    "\nSeleccione una opcion:"));
            
            switch (opcion) {
                case 1:
                    Formulario formulario = new Formulario();
                    formulario.setVisible(true);
                    formulario.setLocationRelativeTo(formulario);
                    break;
                default:
                   
            }
            
        } while (opcion !=3);
        
        
        
    }
}

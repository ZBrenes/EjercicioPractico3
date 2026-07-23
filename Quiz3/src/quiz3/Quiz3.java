/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quiz3;

import javax.swing.JOptionPane;

/**
 *
 * @author Mauricio
 */
public class Quiz3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            int cantProductos=0;
        cantProductos=Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de productos"));
        
        Productos productos[] = new Productos[cantProductos];
        
        for (int i = 0; i < productos.length; i++) {
            String tipoProducto=JOptionPane.showInputDialog("Digite el nombre de estudiante");
            productos[i]= new Productos(tipoProducto, cantProductos);
        }
        
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < productos.length; i++) {
        resultado.append(productos[i].getTipoProducto());
           
        }
        resultado.append("\n");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < cantProductos; j++) {
                int valor;
                Random numeroAleatorio = new Random();
                matriz[i][j]=numeroAleatorio.next
            }
        }
        JOptionPane.showConfirmDialog(null, resultado);
        
    }
    
}

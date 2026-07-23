/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quiz3;

import java.util.Random;

/**
 *
 * @author Mauricio
 */
public class Matriz {
    int Matriz;
    int cantProductos;

    public Matriz(int Matriz, int cantProductos) {
        this.Matriz = Matriz;
        this.cantProductos = cantProductos;
    }
    
    
    
    public void llenarMatriz(){
        int matriz [][] = new int [cantProductos][7];
        for (int i = 0; cantProductos < 10; i++) {
            for (int j = 0; j < 10; j++) {
                int valor;
                Random numeroAleatorio = new Random();
                Matriz[i]][j] =int nextInt = numeroAleatorio.nextInt(0, 100);
                               
            }
        }
        
    }
    
    public String matrizPrint(){
        StringBuilder result = new StringBuilder();
               resultado.append("\n");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < cantProductos; j++) {
            result.append(matriz[i][cantidadProductos]);
            }
            
                
        
    }
}

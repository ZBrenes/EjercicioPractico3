/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quiz3;

import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author Mauricio
 */
public class Productos {
    private String tipoProducto;
    private int cantProductos;

    public Productos(String tipoProducto, int cantProductos) {
        this.tipoProducto = tipoProducto;
        this.cantProductos = cantProductos;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public int getCantProductos() {
        return cantProductos;
    }

    public void setCantProductos(int cantProductos) {
        this.cantProductos = cantProductos;
    }
    
        

        
    
        
        
        
}

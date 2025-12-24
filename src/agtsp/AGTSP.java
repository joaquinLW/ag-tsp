/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package agtsp;

import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import modelo.Ciudad;
import modelo.Generacion;
import modelo.Recorrido;
import vista.Graficador;
import vista.Presentador;

/**
 *
 * @author bater
 */
public class AGTSP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Presentador pres = new Presentador();
        pres.iniciar();
        
        /*Ciudad ciudades[] = new Ciudad[14];
        ciudades[0] = new Ciudad("C1", -6, 9);
        ciudades[1] = new Ciudad("C2", -3, 9);
        ciudades[2] = new Ciudad("C3", -1, 6);
        ciudades[3] = new Ciudad("C4", -3, 4);
        ciudades[4] = new Ciudad("C5", 3, 1);
        ciudades[5] = new Ciudad("C6", 4, 7);
        ciudades[6] = new Ciudad("C7", 8, 8);
        ciudades[7] = new Ciudad("C8", 7, 6);
        ciudades[8] = new Ciudad("C9", 9, 0);
        ciudades[9] = new Ciudad("C10", 6, -5);
        ciudades[10] = new Ciudad("C11", 2, -7);
        ciudades[11] = new Ciudad("C12", -5, -8);
        ciudades[12] = new Ciudad("C13", -8, -2);
        ciudades[13] = new Ciudad("C14", -7, 2);
        
        Recorrido rec = new Recorrido();
        rec.recorridoInicial(ciudades);
        rec.mostrarRecorrido();
        Graficador graf = new Graficador();
        graf.graficarRecorrido(rec);*/
    }
    
}

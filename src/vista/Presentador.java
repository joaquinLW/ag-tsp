/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista;

import java.awt.Panel;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import org.jfree.chart.ChartPanel;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 *
 * @author bater
 */
public class Presentador {
    private VistaPrincipal vista;
    private Generacion gen;
    Recorrido mejor;

    public VistaPrincipal getVista() {
        return vista;
    }

    public void setVista(VistaPrincipal vista) {
        this.vista = vista;
    }

    public Generacion getGen() {
        return gen;
    }

    public void setGen(Generacion gen) {
        this.gen = gen;
    }
    
    public void iniciar(){
        vista = new VistaPrincipal();
        vista.setPresentador(this);
        vista.setVisible(true);
    }
    public DefaultTableModel setColumns(){
        DefaultTableModel matriz = new DefaultTableModel();
        matriz.addColumn("Generacion");
        matriz.addColumn("Recorrido");
        //matriz.addColumn("Ruleta");
        matriz.addColumn("Distancia Total");
        return matriz;
    }
    
    public void setRows(DefaultTableModel matriz, Generacion gen, int i){
        Object fila[] = new Object[3];
        for(Recorrido rec: gen.getRecorridos()){
                fila[0] = i;
                fila[1] = rec.mostrarRecorrido();
           //     fila[2] = gen.getRuleta()[j];
                fila[2] = rec.getFitness();
                matriz.addRow(fila);
            }
        vista.setTabla(matriz);
    }
    
    public void comenzarSimulacion(){
        gen = new Generacion();
        DefaultTableModel matriz = setColumns();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        try{
            gen.setnGen(vista.getNGen());
            gen.setmRec(vista.getMRec());
            gen.setMut(vista.getMut());
            gen.setEps(vista.getEpsilon());
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(vista, "Los campos poseen caracteres invalidos", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        vista.borrarRecorridos();
        gen.comenzarSimulacion(this);
        gen.poblacionInicial(vista.getDistribucion());
        setRows(matriz, gen, 0);
        dataset.addValue(gen.fitnessMedio(), "Fitness Medio", "0");
        dataset.addValue(gen.mejorRecorrido().getFitness(), "Mejor Recorrido", "0");
        mejor = gen.mejorRecorrido();
        for(int i = 1; i <= vista.getNGen(); ++i){
            gen = gen.nuevaGeneracion();
            setRows(matriz, gen, i);
            if(gen.mejorRecorrido().getFitness() > mejor.getFitness())
                mejor = gen.mejorRecorrido();
            dataset.addValue(gen.fitnessMedio(), "Fitness Medio", ""+i);
            dataset.addValue(mejor.getFitness(), "Mejor Recorrido", ""+i);
            vista.setRecorridoPanel(Graficador.graficarRecorrido(gen.mejorRecorrido()), i);
        }
        Graficador.graficarFitness(dataset);
    }
    
   // public void graficarRecorrido(ChartPanel panel){
   //     vista.setRecorridoPanel(panel);
   // }
    
    public void borrarRecorridos(){
        vista.borrarRecorridos();
    }
}

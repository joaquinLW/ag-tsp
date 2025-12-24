/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista;
import java.awt.BasicStroke;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLabel;
import modelo.*;
import org.jfree.chart.*;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.xy.XYDataset;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
/**
 *
 * @author bater
 */
public class Graficador {
    

    
    public static ChartPanel graficarRecorrido(Recorrido rec){
        XYSeriesCollection dataset = new XYSeriesCollection();
        for(int i = 0; i < rec.getRecorrido().size()-1; ++i){
            Ciudad inicio = rec.getRecorrido().get(i);
            Ciudad destino = rec.getRecorrido().get(i+1);
            XYSeries recorrido = new XYSeries("Viaje" + i);
            recorrido.add(inicio.getPosicionX(), inicio.getPosicionY());
            recorrido.add(destino.getPosicionX(), destino.getPosicionY());
            dataset.addSeries(recorrido);
        }
        
        JFreeChart recorridoChart = ChartFactory.createXYLineChart("Mejor Recorrido" + rec.mostrarRecorrido(), "X", "Y", dataset, PlotOrientation.VERTICAL, true, true, false);
        final XYPlot plot = recorridoChart.getXYPlot( );
      
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer( );
        renderer.setDrawSeriesLineAsPath(true);
        plot.setRenderer( renderer );
        ChartPanel panel = new ChartPanel(recorridoChart);
        panel.setMaximumSize(new Dimension(800, 600));
        panel.setSize(600, 400);
        
       /* JFrame ventana;
        ventana = new JFrame("Gráfico de Recorrido");
        ventana.setSize(800, 600);
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.add(panel);
        ventana.setVisible(true);
*/
        return panel;

    }
    
    public static void graficarFitness(DefaultCategoryDataset dataset){
        JFreeChart lineChart = ChartFactory.createLineChart("Evolución de Fitness", 
                                                            "Generación", "Fitness", 
                                                            dataset, PlotOrientation.VERTICAL,
                                                            true, true, false);
        ChartPanel panel = new ChartPanel(lineChart);
        //panel.setSize(800, 600);
        JFrame prueba = new JFrame("Prueba");
        prueba.setSize(800, 800);
        prueba.add(panel);
        //prueba.add(etiqueta);
        prueba.setVisible(true);
        //vistaGrafico.setSize(800, 800);
        //vistaGrafico.setPanel(panel);
        //vistaGrafico.setVisible(true);
    }
}

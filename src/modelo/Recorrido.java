/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author bater
 */
public class Recorrido {
    private ArrayList<Ciudad> recorrido = new ArrayList<>();
    private double fitness;
    private double prob;
    private double fitnessAj;

    public Recorrido() {
        
    }
    public double getFitness() {
        return fitness;
    }

    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    public double getProb() {
        return prob;
    }

    public void setProb(double prob) {
        this.prob = prob;
    }

    public double getFitnessAj() {
        return fitnessAj;
    }

    public ArrayList<Ciudad> getRecorrido() {
        return recorrido;
    }

    public void setRecorrido(ArrayList<Ciudad> recorrido) {
        this.recorrido = recorrido;
    }
    
    
    
    public void recorridoInicial(Ciudad[] ciudades){
        recorrido.removeAll(recorrido);
        for(Ciudad c: ciudades)
            c.setFlag(true);
        do{
            int ran = new Random().nextInt(ciudades.length);
            if(ciudades[ran].isFlag()){
                recorrido.add(ciudades[ran]);
                ciudades[ran].setFlag(false);
            }
                
        }while(recorrido.size() != ciudades.length);
    }
    
    public void calcularFitness(){
        fitness = 0;
        for(int i=0; i<recorrido.size()-1; ++i)
            fitness += recorrido.get(i).getDistancia(recorrido.get(i+1));
        fitness += recorrido.get(recorrido.size()-1).getDistancia(recorrido.get(0));
        fitness = -fitness;
    }
    
    public void ajustarFitness(double min, double eps){
        this.fitnessAj = fitness - min + eps;
        
    }
    
    public String mostrarRecorrido(){
        String cadena = "";
        for(Ciudad c: recorrido){
            cadena += c.getNombre() + ", ";
        }
        return cadena;
    }
    
    public int buscarCiudad(Ciudad c){
        if (c == null) {
            for (int i = 0; i < recorrido.size(); i++)
                if (this.recorrido.get(i)==null)
                    return i;
        } else {
            for (int i = 0; i < recorrido.size(); i++)
                if (c.getPosicionX() == recorrido.get(i).getPosicionX() && c.getPosicionY() == recorrido.get(i).getPosicionY())
                    return i;
        }
        return -1;
    }
}

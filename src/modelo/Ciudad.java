/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

/**
 *
 * @author bater
 */
public class Ciudad {
    private String nombre;
    private double posicionX;
    private double posicionY;
    private boolean flag=true;

    public Ciudad() {
    }

    public Ciudad(String nombre, double posicionX, double posicionY) {
        this.nombre = nombre;
        this.posicionX = posicionX;
        this.posicionY = posicionY;
    }

    public Ciudad(double posicionX, double posicionY) {
        this.posicionX = posicionX;
        this.posicionY = posicionY;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPosicionX() {
        return posicionX;
    }

    public void setPosicionX(double posicionX) {
        this.posicionX = posicionX;
    }

    public double getPosicionY() {
        return posicionY;
    }

    public void setPosicionY(double posicionY) {
        this.posicionY = posicionY;
    }

    public boolean isFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }
    
    
    public double getDistancia(Ciudad c){
        double distancia = Math.sqrt(Math.pow((c.getPosicionX()-this.posicionX), 2)+Math.pow(c.getPosicionY()-this.posicionY, 2));
        return distancia;
    }

    @Override
    public String toString() {
        return "Ciudad{"+ posicionX + "," + posicionY + '}';
    }
    
}

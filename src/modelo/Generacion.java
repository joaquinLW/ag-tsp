/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.util.ArrayList;
import java.util.Random;
import vista.Presentador;

/**
 *
 * @author bater
 */
public class Generacion {
    private ArrayList<Recorrido>recorridos = new ArrayList<>();
    private int nGen;
    private int mRec;
    private int dist;
    private double eps = 0.01;
    private double ruleta[];
    private double mut = 0.1;
    private Ciudad[] ciudades;
    private Recorrido mejor;

    public void setMut(double mut) {
        this.mut = mut;
    }

    public int getnGen() {
        return nGen;
    }

    public void setnGen(int nGen) {
        this.nGen = nGen;
    }

    public int getmRec() {
        return mRec;
    }

    public void setmRec(int mRec) {
        this.mRec = mRec;
    }

    public double[] getRuleta() {
        return ruleta;
    }

    public int getDist() {
        return dist;
    }

    public void setDist(int dist) {
        this.dist = dist;
    }

    public ArrayList<Recorrido> getRecorridos() {
        return recorridos;
    }

    public double getEps() {
        return eps;
    }

    public void setEps(double eps) {
        this.eps = eps;
    }

    public void setDistribucion(int dist){
        if(dist == 3){
            ciudades = new Ciudad[14];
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
        }else if(dist == 0){
            ciudades = new Ciudad[14];
            ciudades[0] = new Ciudad("C1", -7.5984, -1.9725);
            ciudades[1] = new Ciudad("C2", -6.7323, 1.8807);
            ciudades[2] = new Ciudad("C3", -2.7165, 4.2661);
            ciudades[3] = new Ciudad("C4", -1.2992, 5.5505);
            ciudades[4] = new Ciudad("C5", -6.1024, 8.945);
            ciudades[5] = new Ciudad("C6", -2.4803, 8.945);
            ciudades[6] = new Ciudad("C7", 4.2913, 7.0183);
            ciudades[7] = new Ciudad("C8", 7.0472, 6.1009);
            ciudades[8] = new Ciudad("C9", 8.1496, 8.4862);
            ciudades[9] = new Ciudad("C10", 8.937, 0.59633);
            ciudades[10] = new Ciudad("C11", 2.6378, 0.68807);
            ciudades[11] = new Ciudad("C12", 6.1811, -4.633);
            ciudades[12] = new Ciudad("C13", 1.7717, -7.0183);
            ciudades[13] = new Ciudad("C14", -5.1575, -8.4862);
        }else if(dist == 1){
            ciudades = new Ciudad[23];
            ciudades[0] = new Ciudad("C1", -7.3963, 6.8222);
            ciudades[1] = new Ciudad("C2", -6.1521, 4.4315);
            ciudades[2] = new Ciudad("C3", -8.4562, 2.0991);
            ciudades[3] = new Ciudad("C4", -3.5253, 0.87464);
            ciudades[4] = new Ciudad("C5", -5.2765, -3.6735);
            ciudades[5] = new Ciudad("C6", -8.3641, -7.3469);
            ciudades[6] = new Ciudad("C7", -4.0323, -8.8047);
            ciudades[7] = new Ciudad("C8", -1.1751, -4.2566);
            ciudades[8] = new Ciudad("C9", 0.9447, -7.8134);
            ciudades[9] = new Ciudad("C10", 3.4332, -5.0729);
            ciudades[10] = new Ciudad("C11", 6.0138, -7.3469);
            ciudades[11] = new Ciudad("C12", 6.4747, -3.4985);
            ciudades[12] = new Ciudad("C13", 6.2442, 1.2245);
            ciudades[13] = new Ciudad("C14", 6.3364, 5.9475);
            ciudades[14] = new Ciudad("C15", 3.9862, 8.5131);
            ciudades[15] = new Ciudad("C16", -0.99078, 8.6297);
            ciudades[16] = new Ciudad("C17", -5.4147, 8.2216);
            ciudades[17] = new Ciudad("C18", -2.9724, 8.5714);
            ciudades[18] = new Ciudad("C19", 1.5438, 6.2391);
            ciudades[19] = new Ciudad("C20", 8.318, 3.3819);
            ciudades[20] = new Ciudad("C21", -6.7512, -0.34985);
            ciudades[21] = new Ciudad("C22", -5.3226, 3.0904);
            ciudades[22] = new Ciudad("C23", -4.3088, 1.8076);
        }else if(dist == 2){
            ciudades = new Ciudad[50];
            ciudades[0] = new Ciudad("C1", 25, 11);
            ciudades[1] = new Ciudad("C2", 25, 15);
            ciudades[2] = new Ciudad("C3", 25, 22);
            ciudades[3] = new Ciudad("C4", 25, 23);
            ciudades[4] = new Ciudad("C5", 25, 24);
            ciudades[5] = new Ciudad("C6", 25, 26);
            ciudades[6] = new Ciudad("C7", 25, 28);
            ciudades[7] = new Ciudad("C8", 25, 29);
            ciudades[8] = new Ciudad("C9", 25, 9);
            ciudades[9] = new Ciudad("C10", 28, 16);
            ciudades[10] = new Ciudad("C11", 28, 20);
            ciudades[11] = new Ciudad("C12", 28, 28);
            ciudades[12] = new Ciudad("C13", 28, 30);
            ciudades[13] = new Ciudad("C14", 28, 34);
            ciudades[14] = new Ciudad("C15", 28, 40);
            ciudades[15] = new Ciudad("C16", 28, 43);
            ciudades[16] = new Ciudad("C17", 28, 47);
            ciudades[17] = new Ciudad("C18", 32, 26);
            ciudades[18] = new Ciudad("C19", 32, 31);
            ciudades[19] = new Ciudad("C20", 33, 15);
            ciudades[20] = new Ciudad("C21", 33, 26);
            ciudades[21] = new Ciudad("C22", 33, 29);
            ciudades[22] = new Ciudad("C23", 33, 31);
            ciudades[23] = new Ciudad("C24", 34, 15);
            ciudades[24] = new Ciudad("C25", 34, 26);
            ciudades[25] = new Ciudad("C26", 34, 29);
            ciudades[26] = new Ciudad("C27", 34, 31);
            ciudades[27] = new Ciudad("C28", 34, 38);
            ciudades[28] = new Ciudad("C29", 34, 41);
            ciudades[29] = new Ciudad("C30", 34, 5);
            ciudades[30] = new Ciudad("C31", 35, 17);
            ciudades[31] = new Ciudad("C32", 35, 31);
            ciudades[32] = new Ciudad("C33", 38, 16);
            ciudades[33] = new Ciudad("C34", 38, 20);
            ciudades[34] = new Ciudad("C35", 38, 30);
            ciudades[35] = new Ciudad("C36", 38, 34);
            ciudades[36] = new Ciudad("C37", 40, 22);
            ciudades[37] = new Ciudad("C38", 41, 23);
            ciudades[38] = new Ciudad("C39", 41, 32);
            ciudades[39] = new Ciudad("C40", 41, 34);
            ciudades[40] = new Ciudad("C41", 41, 35);
            ciudades[41] = new Ciudad("C42", 41, 36);
            ciudades[42] = new Ciudad("C43", 48, 22);
            ciudades[43] = new Ciudad("C44", 48, 27);
            ciudades[44] = new Ciudad("C45", 48, 6);
            ciudades[45] = new Ciudad("C46", 51, 45);
            ciudades[46] = new Ciudad("C47", 51, 47);
            ciudades[47] = new Ciudad("C48", 56, 25);
            ciudades[48] = new Ciudad("C49", 57, 12);
            ciudades[49] = new Ciudad("C50", 57, 25);
        }
    }
    public void poblacionInicial(int dist){
    for(int i=0; i<mRec; ++i){
        Recorrido rec = new Recorrido();
        setDistribucion(dist);
        rec.recorridoInicial(ciudades);
        rec.calcularFitness();
        recorridos.add(rec);
    }
}
    public void calcularProb(){
        Recorrido min = recorridos.get(0);
        for(Recorrido rec : recorridos){
            if(rec.getFitness()<min.getFitness())
                min = rec;
        }
        double sum = 0;
        for(Recorrido rec: recorridos){
            rec.ajustarFitness(min.getFitness(), eps);
            sum += rec.getFitnessAj();
        }
        for(Recorrido rec: recorridos)
            rec.setProb(rec.getFitnessAj() / sum);
    }

    public void armarRuleta(){
        calcularProb();
        this.ruleta = new double[recorridos.size()];
        ruleta[0] = recorridos.get(0).getProb();
        double prueba = ruleta[0];
        for(int i=1; i<ruleta.length; ++i){
            ruleta[i] = ruleta[i-1] + recorridos.get(i).getProb();
        }
    }
    
    public Recorrido seleccion(){
        //armarRuleta();
        Recorrido rec = null;
        double tiro = Math.random();
        double boundUp, boundDown=0;
        int index = 0;
        do{
            boundUp = ruleta[index];
            if(tiro < boundUp && tiro >= boundDown)
                rec = recorridos.get(index);
            boundDown = boundUp;
            ++index;
        }while(rec == null);
        return rec;
    }
    
    public Recorrido[] partialMapCrossover(){
        int cut1, cut2;
        do{
            cut1 = new Random().nextInt((recorridos.get(0).getRecorrido().size()-2)) + 1;
            cut2 = new Random().nextInt(recorridos.get(0).getRecorrido().size()-2) + 1;
            if(cut1 > cut2){                //Ordenar los puntos de corte
            int aux = cut1;
            cut1 = cut2;
            cut2 = aux;
        }}while(cut2 == cut1 || ((cut2-cut1) == 1) || cut1 < 2);
        Recorrido rec1 = seleccion();
        Recorrido rec2 = seleccion();
        boolean flag1[] = new boolean[rec1.getRecorrido().size()];
        boolean flag2[] = new boolean[rec1.getRecorrido().size()];
        Recorrido hijo1 = new Recorrido();
        Recorrido hijo2 = new Recorrido();
        for(int i = 0; i < rec1.getRecorrido().size(); ++i){
            flag1[i] = true;
            flag2[i] = true;
        }
        for(int i = 0; i < cut1; ++i){ // Bucle para el primer intervalo de ambos hijos
            Ciudad c1 = rec1.getRecorrido().get(i); 
            Ciudad c2 = rec2.getRecorrido().get(i);
            hijo1.getRecorrido().add(c1); 
            hijo2.getRecorrido().add(c2);
            int ind1 = rec2.buscarCiudad(c1);
            int ind2 = rec1.buscarCiudad(c2);
            flag1[ind2] = false; //setFlag(false) en el padre opuesto
            flag2[ind1] = false; //de las primeras ciudades agregadas 
        }
        for(int i = cut2 + 1; i < rec1.getRecorrido().size(); ++i){ //Bucle para setear en false los
            Ciudad c1 = rec1.getRecorrido().get(i);             //elementos del ultimo intervalo
            Ciudad c2 = rec2.getRecorrido().get(i);
            int ind1 = rec2.buscarCiudad(c1);
            int ind2 = rec1.buscarCiudad(c2);
            flag1[ind2] = false; //setFlag(false) en el padre opuesto
            flag2[ind1] = false; //de las primeras ciudades agregadas 
        }
        for(int i = 0; i < rec1.getRecorrido().size(); ++i){    //Bucle para cargar las ciudades del intervalo central
            Ciudad c1 = rec1.getRecorrido().get(i);
            Ciudad c2 = rec2.getRecorrido().get(i);
            if(flag1[i])
                hijo2.getRecorrido().add(c1);
            if(flag2[i])
                hijo1.getRecorrido().add(c2);
        }
        for(int i = cut2 + 1; i < rec1.getRecorrido().size(); ++i){ //Bucle para agregar las ciudades del
            Ciudad c1 = rec1.getRecorrido().get(i);             //ultimo intervalo a los hijos respectivos
            Ciudad c2 = rec2.getRecorrido().get(i);
            hijo1.getRecorrido().add(c1);
            hijo2.getRecorrido().add(c2);
        }
        Recorrido[] hijos = new Recorrido[2];
        hijos[0] = hijo1;
        hijos[1] = hijo2;
        return hijos;
    }
    
    public Recorrido swapMutation(Recorrido rec){
        int rnd1 = new Random().nextInt(rec.getRecorrido().size());
        int rnd2 = new Random().nextInt(rec.getRecorrido().size());
        Ciudad aux = rec.getRecorrido().get(rnd1);
        rec.getRecorrido().set(rnd1, rec.getRecorrido().get(rnd2));
        rec.getRecorrido().set(rnd2, aux);
        rec.calcularFitness();
        return rec;
    }
    
    public Recorrido adjointSwapMutation(Recorrido rec){
        int rnd = new Random().nextInt(rec.getRecorrido().size()-1);
        Ciudad aux = rec.getRecorrido().get(rnd);
        rec.getRecorrido().set(rnd, rec.getRecorrido().get(rnd+1));
        rec.getRecorrido().set(rnd+1, aux);
        rec.calcularFitness();
        return rec;
    }
    
    public Recorrido shiftMutation(Recorrido rec){
        int rnd1 = new Random().nextInt(rec.getRecorrido().size());
        int rnd2 = new Random().nextInt(rec.getRecorrido().size());
        if(rnd2 < rnd1){
            int aux = rnd1;
            rnd1 = rnd2;
            rnd2 = aux;
        }
        Ciudad aux = rec.getRecorrido().get(rnd2);
        for(int i = rnd2; i > rnd1 ; --i)
            rec.getRecorrido().set(i, rec.getRecorrido().get(i-1));
        rec.getRecorrido().set(rnd1, aux);
        return rec;
    }
    
    public Generacion nuevaGeneracion(){
        Generacion newPop = new Generacion();
        armarRuleta();
        while(newPop.getRecorridos().size() < recorridos.size()-1){
            Recorrido[] cross = partialMapCrossover();
            if(Math.random() < mut){
                double random = Math.random();
                if(random < 0.33){
                    cross[0] = swapMutation(cross[0]);
                }else{
                    if(random < 0.66){
                        cross[0] = adjointSwapMutation(cross[0]);
                    }else{
                        cross[0] = shiftMutation(cross[0]);
                    }
                }
            }
            if(Math.random() < mut){
                double random = Math.random();
                if(random < 0.33){
                    cross[1] = swapMutation(cross[0]);
                }else{
                    if(random < 0.66){
                        cross[1] = adjointSwapMutation(cross[0]);
                    }else{
                        cross[1] = shiftMutation(cross[0]);
                    }
                }
            }
            cross[0].calcularFitness();
            cross[1].calcularFitness();
            newPop.getRecorridos().add(cross[0]);
            newPop.getRecorridos().add(cross[1]);
        }
        if(recorridos.size()%2 != 0) 
            newPop.getRecorridos().add(mejorRecorrido());
        newPop.setDistribucion(this.getDist());
        newPop.setMut(mut);
        newPop.setmRec(mRec);
        this.recorridos = newPop.getRecorridos();
        armarRuleta();
        return newPop;
    }
        
    
    public Recorrido mejorRecorrido(){
        Recorrido mejorRec = recorridos.get(0);
        for(Recorrido rec : recorridos)
            if(rec.getFitness()>mejorRec.getFitness())
                mejorRec = rec;
        this.mejor = mejorRec;
        return mejorRec;
    }

    public void comenzarSimulacion(Presentador vista){
        this.nGen = nGen;
        this.mRec = mRec;
        this.mut = mut;
        this.eps = eps;
        /*poblacionInicial();
        simulacion.add(this);
        for(int i = 1; i < nGen; ++i){
            try{
                vista.borrarRecorridos();
            vista.graficarRecorrido(Graficador.graficarRecorrido(this.mejorRecorrido()));
            Thread.sleep(500);
            }catch(Exception e){
                System.out.println("Error");
            }
            simulacion.add(nuevaGeneracion());
        }
        */
    }
    public double fitnessMedio(){
        double ac = 0;
        for(Recorrido rec: recorridos)
            ac += rec.getFitness();
        return ac / recorridos.size();
    }
}

package br.com.jones.formageometrica.core;

import br.com.jones.formageometrica.model.FormaGeometrica;
import br.com.jones.formageometrica.model.InterfaceForma2D;

public class Circulo extends FormaGeometrica implements InterfaceForma2D {
    private double raio;

    public Circulo(double raio) {
        super();
        this.raio = raio;
    }

    @Override
    public double calculaArea() {
        return Math.pow(this.raio,2) * Math.PI;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * this.raio;
    }

    @Override
    public String toString() {
        return "Circulo de Raio "+this.raio+ "A: "+this.calculaArea()+" - P: "+calcularPerimetro();
    }
}

package br.com.jones.formageometrica.core;

import br.com.jones.formageometrica.model.FormaGeometrica;
import br.com.jones.formageometrica.model.InterfaceForma2D;

public class Quadrado extends FormaGeometrica implements InterfaceForma2D {
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calculaArea() {
        return this.lado * this.lado;
    }

    @Override
    public double calcularPerimetro() {
        return this.lado * 4;
    }

    @Override
    public String toString() {
        return "Quadrado de lado "+this.lado+ " A: "+this.calculaArea()+ " - P: ;"+ this.calcularPerimetro();
    }
}

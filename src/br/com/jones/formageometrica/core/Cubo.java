package br.com.jones.formageometrica.core;

import br.com.jones.formageometrica.model.FormaGeometrica;
import br.com.jones.formageometrica.model.InterfaceForma2D;
import br.com.jones.formageometrica.model.InterfaceForma3D;

public class Cubo extends FormaGeometrica implements InterfaceForma2D, InterfaceForma3D {
    private double lado;

    public Cubo(double lado) {
        super();
        this.lado = lado;
    }

    @Override
    public double calculaArea() {
        return Math.pow(this.lado, 2);
    }

    @Override
    public double calcularPerimetro() {
        return this.lado * 4;
    }

    @Override
    public double calcularVolume() {
        return Math.pow(this.lado, 3);
    }

    @Override
    public String toString() {
        return "Cubo de lado "+this.lado+ " A: "+this.calculaArea()+ " - P:"+calcularPerimetro()+" - "+calcularVolume();
    }
}

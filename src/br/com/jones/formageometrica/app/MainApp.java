package br.com.jones.formageometrica.app;

import br.com.jones.formageometrica.core.Circulo;
import br.com.jones.formageometrica.core.Cubo;
import br.com.jones.formageometrica.core.Paralelepipedo;
import br.com.jones.formageometrica.core.Quadrado;
import br.com.jones.formageometrica.model.FormaGeometrica;

public class MainApp {
    public static void main(String[] args) {
        FormaGeometrica formas[];
        formas = new FormaGeometrica[4];

        formas[0] = new Quadrado(3);
        formas[1] = new Circulo(2);
        formas[2] = new Paralelepipedo(3,2, 5);
        formas[3] = new Cubo(4);

        for (FormaGeometrica f: formas){
            System.out.println(f);
        }
    }
}

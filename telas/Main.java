package telas;

import dominio.Animal;

public class Main {

    public static void main(String[] args) {

        Animal ralfi = new Animal();
        ralfi.modificaNome("Ralfi");
        ralfi.modificaIdade(-16);

        ralfi.emitirSom();
    }
}
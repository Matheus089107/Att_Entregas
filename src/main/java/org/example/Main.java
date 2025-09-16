package org.example;

import org.example.servise.LogisticaEntregas;

public class Main {
    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("  Sistema de Logística de Entregas  ");
        System.out.println("=====================================");

        // Chama o menu principal
        LogisticaEntregas menu = new LogisticaEntregas();
        menu.inicio();

        System.out.println("Encerrando aplicação. Até logo!");
    }
}

package view;

import controller.ExibePilhaController;
import pilha.PilhaInt;

public class Principal {
    public static void main(String[] args) {
        // Pilhas conforme a figura (topo é o elemento superior)
        // P1 topo→ 10, 25, 30, 40
        // P2 topo→ 15, 28, 60, 34
        // P3 topo→ 35, 20
        PilhaInt P1 = new PilhaInt();
        PilhaInt P2 = new PilhaInt();
        PilhaInt P3 = new PilhaInt();

        // Empilha base->topo para obter o topo desejado
        P1.push(40); P1.push(30); P1.push(25); P1.push(10);
        P2.push(34); P2.push(60); P2.push(28); P2.push(15);
        P3.push(20); P3.push(35);

        ExibePilhaController c = new ExibePilhaController();
        c.exibePilha(P1, P2, P3, 5); // imprime 5 valores: 10, 15, 25, 28, 30
    }
}
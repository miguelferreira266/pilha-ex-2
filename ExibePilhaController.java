        package controller;

        import pilha.PilhaInt;

        public class ExibePilhaController {
            public void exibePilha(PilhaInt P1, PilhaInt P2, PilhaInt P3, int pops) {
                PilhaInt A1 = new PilhaInt();
                PilhaInt A2 = new PilhaInt();

                while (!P1.isEmpty() || !P2.isEmpty()) {
                    if (!P1.isEmpty()) A1.push(P1.pop());
                    if (!P2.isEmpty()) A1.push(P2.pop());
                }
                while (!P3.isEmpty()) A1.push(P3.pop());
                while (!A1.isEmpty()) A2.push(A1.pop());

                System.out.println("Saída no console (" + pops + " pops):");
                for (int i = 0; i < pops; i++) {
                    if (A2.isEmpty()) break;
                    System.out.println(A2.pop());
                }

                System.out.println("
Estado final:");
                System.out.println("P1: " + P1);
                System.out.println("P2: " + P2);
                System.out.println("P3: " + P3);
                System.out.println("A1: " + A1);
                System.out.println("A2: " + A2);
            }
        }
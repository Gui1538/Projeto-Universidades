package University.prova.teste;


import universidade.prova.ProvaAV3UCB;
import universidade.prova.ProvaFafifo;
import universidade.prova.ProvaFinalFafifo;
import universidade.prova.ProvaUCB;

public class Main {
    public static void main(String[] args) {
        ProvaUCB ucb = new ProvaUCB(4.0, 3.0, 4.5, false);

        System.out.println("========================================");
        System.out.println("           UNIVERSIDADE UCB             ");
        System.out.println("========================================");
        System.out.printf("AV1: %.1f  (peso %d)%n", ucb.getAV1(), (int) ucb.getPO1());
        System.out.printf("AV2: %.1f  (peso %d)%n", ucb.getAV2(), (int) ucb.getPO2());
        System.out.printf("AV3: %.1f  (peso %d)  [prova final]%n", ucb.getAV3(), (int) ucb.getPO3());
        System.out.printf("Media minima para aprovacao: %.1f%n", ucb.getMediaMin());
        System.out.println("----------------------------------------");
        System.out.printf("Media (sem AV3): %.2f%n", ucb.calcularMedia());
        if (ucb.aprovado()) {
            System.out.println("Situacao: APROVADO");
        } else {
            System.out.println("Situacao: REPROVADO");
        }

        // Verificando prova final (AV3 substitui a menor entre AV1 e AV2)
        ProvaAV3UCB provaFinalUCB = ucb.getProvaFinalUniversidade();
        if (provaFinalUCB.habilitadoRealizarProva()) {
            double mediaComAV3 = provaFinalUCB.calcularMedia();
            System.out.println("----------------------------------------");
            System.out.printf("Realizou AV3 (%.1f), substituiu menor nota%n", ucb.getAV3());
            System.out.printf("Media (com AV3): %.2f%n", mediaComAV3);
            if (ucb.aprovado()) {
                System.out.println("Situacao: APROVADO");
            } else {
                System.out.println("Situacao: REPROVADO");
            }
        }

        System.out.println();

        // ============================================================
        //  PROVA FAFIFO
        //  Pesos: AV1=1, AV2=1, AV3=3 | Média mínima: 6.0
        //  Média = (AV1*1 + AV2*1 + AV3*3) / 5
        // ============================================================
        ProvaFafifo fafifo = new ProvaFafifo(5.0, 4.0, 0.0, false);

        System.out.println("========================================");
        System.out.println("         UNIVERSIDADE FAFIFO            ");
        System.out.println("========================================");
        System.out.printf("AV1: %.1f  (peso %d)%n", fafifo.getAV1(), (int) fafifo.getPO1());
        System.out.printf("AV2: %.1f  (peso %d)%n", fafifo.getAV2(), (int) fafifo.getPO2());
        System.out.printf("AV3: %.1f  (peso %d)  [prova final]%n", fafifo.getAV3(), (int) fafifo.getPO3());
        System.out.printf("Média mínima para aprovação: %.1f%n", fafifo.getMediaMin());
        System.out.println("----------------------------------------");
        System.out.printf("Média (sem AV3): %.2f%n", fafifo.calcularMedia());
        if (fafifo.aprovado()) {
            System.out.println("Situacao: APROVADO");
        } else {
            System.out.println("Situacao: REPROVADO");
        }

        // Verificando prova final (AV3 só pode ser feita se não aprovado)
        ProvaFinalFafifo provaFinalFafifo = fafifo.getProvaFinalUniversidade();
        if (provaFinalFafifo.habilitadoRealizarProva()) {
            fafifo.setAV3(8.0); // aluno realiza a prova final
            fafifo.setIndicador(true);
            ProvaFinalFafifo provaComNota = fafifo.getProvaFinalUniversidade();
            double mediaComAV3 = provaComNota.calcularMedia();
            System.out.println("----------------------------------------");
            System.out.printf("Habilitado para AV3, realizou prova (%.1f)%n", fafifo.getAV3());
            System.out.printf("Media (com AV3): %.2f%n", mediaComAV3);
            if (fafifo.aprovado()) {
                System.out.println("Situacao: APROVADO");
            } else {
                System.out.println("Situacao: REPROVADO");
            }
        } else {
            System.out.println("Nao habilitado para AV3 (ja aprovado).");
        }

        System.out.println("========================================");
    }
}
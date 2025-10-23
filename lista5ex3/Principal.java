package lista5ex3;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<Frete> fretes = new ArrayList<>();

        fretes.add(new FreteMotoboy());
        fretes.add(new FreteCorreios());
        fretes.add(new FreteRetirada());

        String cep = "12345000";
        double peso = 3.5;

        double menorValor = Double.MAX_VALUE;
        int menorPrazo = Integer.MAX_VALUE;

        Frete freteMaisBarato = null;
        Frete freteMaisRapido = null;

        for (Frete frete : fretes) {
            double valor = frete.valor(peso, cep);
            int prazo = frete.prazo(cep);

            if (valor < menorValor) {
                menorValor = valor;
                freteMaisBarato = frete;
            }

            if (prazo < menorPrazo) {
                menorPrazo = prazo;
                freteMaisRapido = frete;
            }
        }

        System.out.println("frete mais barato: " + freteMaisBarato.getClass().getSimpleName() + " - R$ " + menorValor);
        System.out.println("frete mais rapido: " + freteMaisRapido.getClass().getSimpleName() + " - " + menorPrazo + " dia(s)");
    }
}

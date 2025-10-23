package lista5ex3;

public class FreteRetirada extends FreteBase implements Frete {
    @Override
    public double valor(double peso, String cep) {
        super.valor(peso, cep);
        System.out.println("Frete RETIRADA: cliente retira na loja.");
        return 0;
    }

    @Override
    public int prazo(String cep) {
        super.prazo(cep);
        System.out.println("Prazo: retirada imediata.");
        return 0;
    }
}

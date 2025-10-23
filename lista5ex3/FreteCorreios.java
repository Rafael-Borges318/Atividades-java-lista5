package lista5ex3;

public class FreteCorreios extends FreteBase implements Frete {
    @Override
    public double valor(double peso, String cep) {
        super.valor(peso, cep);
        double preco;

        if (peso <= 1) preco = 20;
        else if (peso <= 5) preco = 35;
        else preco = 50;

        System.out.println("Frete CORREIOS: R$ " + preco);
        return preco;
    }

    @Override
    public int prazo(String cep) {
        super.prazo(cep);
        System.out.println("Prazo: 5 dias úteis.");
        return 5;
    }
}

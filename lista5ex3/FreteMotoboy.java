package lista5ex3;

public class FreteMotoboy extends FreteBase implements Frete {
    @Override
    public double valor(double peso, String cep) {
        super.valor(peso, cep);

        if (cep.startsWith("123")) {
            double preco = 10 + peso * 2;
            System.out.println("Frete MOTOBOY: R$ " + preco);
            return preco;
        } else {
            System.out.println("Frete MOTOBOY indisponível para este CEP.");
            return Double.MAX_VALUE;
        }
    }

    @Override
    public int prazo(String cep) {
        super.prazo(cep);
        if (cep.startsWith("123")) {
            System.out.println("Prazo: 1 dia útil.");
            return 1;
        } else {
            return Integer.MAX_VALUE;
        }
    }
}

package lista5ex1;

public class EmailAviso extends AvisoBase implements Aviso{
    @Override
    public String status() {
        return super.status();
    }

    @Override
    public void enviar(String mensagem, String destino) {
        super.enviar(mensagem, destino);
        System.out.println("Email enviado" + destino);
    }
}

package lista5ex1;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        Aviso email = new EmailAviso();
        Aviso sms = new SmsAviso();
        Aviso push = new PushAviso();

        email.enviar("Bem-vindo à Central de Avisos!", "usuario@exemplo.com");
        System.out.println(email.status());


        sms.enviar("Bem-vindo à Central de Avisos!", "51999999999");
        System.out.println(sms.status());


        push.enviar("Bem-vindo à Central de Avisos!", "34636dfg4dfs34r3");
        System.out.println(push.status());

    }
}
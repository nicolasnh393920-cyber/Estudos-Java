/*
Exercício 18
ENVIO DE MENSAGENS DE MARKETING (INTERFACES FUNCIONAIS E LAMBDA)

Considere:
Parte A - Criar uma interface funcional ServicoMensagem com um método que recebe a mensagem como parâmetro.
Parte B - Implementar o envio da mesma mensagem para diferentes serviços: SMS, E-mail, Redes Sociais e WhatsApp.
Parte C - Executar o envio para todos os serviços na classe principal usando expressões Lambda.

LÓGICA APLICADA:
// Como ServicoMensagem possui apenas um método abstrato (Interface Funcional), podemos implementar cada canal de envio de forma enxuta com Lambdas, mantendo o mesmo contrato.
*/

import java.util.List;

@FunctionalInterface
interface ServicoMensagem {
    void enviar(String mensagem);
}

public class Exercicio18 {
    public static void main(String[] args) {
        String mensagemCampanha = "Promoção relâmpago: 50% OFF hoje!";

        ServicoMensagem sms = msg -> System.out.println("[SMS] Enviando: " + msg);
        ServicoMensagem email = msg -> System.out.println("[E-MAIL] Enviando: " + msg);
        ServicoMensagem redesSociais = msg -> System.out.println("[REDES SOCIAIS] Postando: " + msg);
        ServicoMensagem whatsapp = msg -> System.out.println("[WHATSAPP] Disparando: " + msg);

        List<ServicoMensagem> servicos = List.of(sms, email, redesSociais, whatsapp);
        servicos.forEach(servico -> servico.enviar(mensagemCampanha));
    }
} 
    


package br.com.elastech.assistente.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

/**
 * Toda a conversa com a IA mora aqui.
 * A aula monta esta classe em quatro passos; cada linha marcada diz em que passo ela entra.
 */
@Service
public class AssistenteService {

    // PASSO 2: a personalidade e os limites da assistente (o role "system")
    private static final String SISTEMA = """
            Você é a assistente virtual do Banco Elas.
            Responda em português, em no máximo três frases.
            Se a pergunta não for sobre o banco, diga com educação que só ajuda com assuntos do Banco Elas. E pode informar as horas.
            """;

    private final ChatClient chat;

    // O Spring entrega o ChatClient.Builder já configurado com o Groq (application.properties),
    // o ChatMemory, que guarda as conversas, e as Ferramentas (um @Component nosso).
    public AssistenteService(ChatClient.Builder builder, ChatMemory memoria, Ferramentas ferramentas) {
        this.chat = builder
                .defaultSystem(SISTEMA)   //system prompt                                            // PASSO 2
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(memoria).build())  // PASSO 3 memória
                .defaultTools(ferramentas)                                           // PASSO 4 ferramentas que você cria pra sua ia
                .build();                                                            // PASSO 1
    }

    public String perguntar(String conversa, String texto) {
        return chat.prompt()                                                 // PASSO 1: começa um pedido
                .user(texto)                                                 // PASSO 1: o role "user"
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversa)) // PASSO 3: de quem é a memória
                .call()                                                      // PASSO 1: o POST pro Groq
                .content();                                                  // PASSO 1: só o texto da resposta
    }
}
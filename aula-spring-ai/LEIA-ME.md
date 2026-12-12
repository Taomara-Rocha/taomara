# Aula: Spring AI

Uma assistente com IA feita em Java. O Spring AI conversa com o Groq: é o mesmo `POST` que fizemos na aula de terça
com `requests`, só que em poucas linhas e com memória.

## O mapa

```
br.com.elastech.assistente
├── AssistenteApplication
├── controller/   AssistenteController   POST /assistente   (só encaminha)
├── service/      AssistenteService      toda a conversa com a IA
└── dto/          Pergunta, Resposta     o JSON que chega e o que volta
```

E o `application.properties`, com o endereço do Groq, o modelo e o nome da variável da chave.

## Antes de rodar: a chave do Groq

No IntelliJ: no canto de cima, a configuração `AssistenteApplication` → **Edit Configurations…** →
**Modify options** → **Environment variables** → `GROQ_API_KEY=gsk_...`

Sem ela, a aplicação nem sobe: o erro diz `Could not resolve placeholder 'GROQ_API_KEY'`.

## Como rodar

1. **File → Open** → a pasta do projeto → **Open as Project**. Esperar o Maven baixar tudo.
2. Rodar a `AssistenteApplication` (porta 8080).
3. Abrir o Swagger: http://localhost:8080/swagger-ui/index.html → `POST /assistente` → **Try it out**.

## A aula em três passos

O `AssistenteService` já vem com os três passos prontos, cada linha marcada com o passo em que entra.
Pra mostrar a evolução, comece pelo passo 1 e vá acrescentando.

### Passo 1: perguntar

```java
public AssistenteService(ChatClient.Builder builder) {
    this.chat = builder.build();
}

public String perguntar(String conversa, String texto) {
    return chat.prompt()
            .user(texto)
            .call()
            .content();
}
```

| `{"conversa": "ana", "texto": ...}` | O que observar |
|---|---|
| "O que é um Pix?" | A IA responde, mas do jeito que quiser: longo, sem saber que é um banco |
| "Qual é a capital da França?" | Responde normalmente: ainda não tem limites |

### Passo 2: dar personalidade (o system)

O construtor ganha o `defaultSystem`:

```java
this.chat = builder
        .defaultSystem(SISTEMA)
        .build();
```

| `{"conversa": "ana", "texto": ...}` | O que observar |
|---|---|
| "O que é um Pix?" | Resposta curta, no máximo três frases, como assistente do banco |
| "Qual é a capital da França?" | Agora ela recusa: só ajuda com o Banco Elas |
| "Oi, meu nome é Ana." e depois "Qual é o meu nome?" | Não sabe: cada pergunta chega sozinha |

### Passo 3: dar memória

O construtor recebe o `ChatMemory` e ganha o `defaultAdvisors`; o `perguntar` ganha o `.advisors(...)`:

```java
public AssistenteService(ChatClient.Builder builder, ChatMemory memoria) {
    this.chat = builder
            .defaultSystem(SISTEMA)
            .defaultAdvisors(MessageChatMemoryAdvisor.builder(memoria).build())
            .build();
}

public String perguntar(String conversa, String texto) {
    return chat.prompt()
            .user(texto)
            .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversa))
            .call()
            .content();
}
```

| `{"conversa": ..., "texto": ...}` | O que observar |
|---|---|
| `ana`: "Oi, meu nome é Ana." | Ela se apresenta |
| `ana`: "Qual é o meu nome?" | Agora sabe: a memória funcionou |
| `bia`: "Qual é o meu nome?" | Não sabe: outra conversa, outra memória |

O advisor de memória faz sozinho o que fizemos na terça com a lista que crescia: guarda cada pergunta e resposta
e manda o histórico junto na próxima pergunta. Ele guarda as últimas 20 mensagens de cada conversa.

## Se der erro

| O que aparece | O que é |
|---|---|
| `Could not resolve placeholder 'GROQ_API_KEY'` | Faltou a variável de ambiente (Antes de rodar) |
| Erro 401 vindo do Groq | A chave foi copiada errada |
| Erro 404 com *model* vindo do Groq | O modelo mudou: troque `spring.ai.openai.chat.model` por um da lista em console.groq.com/docs/models |
| Erro 429 vindo do Groq | Muitas perguntas em pouco tempo no plano grátis: espere um minuto |

## Versões

Spring Boot 4.1.2, Java 25, Spring AI 2.0.2, springdoc 3.1.0.

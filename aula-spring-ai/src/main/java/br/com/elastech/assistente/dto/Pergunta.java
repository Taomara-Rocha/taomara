package br.com.elastech.assistente.dto;

/**
 * O JSON que chega.
 * conversa: um nome qualquer que separa a memória de cada pessoa ("ana", "bia"...).
 * texto: a mensagem.
 */
public record Pergunta(String conversa, String texto) {
}

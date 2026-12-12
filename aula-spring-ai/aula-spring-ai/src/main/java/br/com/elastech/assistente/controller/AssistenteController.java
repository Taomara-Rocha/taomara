package br.com.elastech.assistente.controller;

import br.com.elastech.assistente.dto.Pergunta;
import br.com.elastech.assistente.dto.Resposta;
import br.com.elastech.assistente.service.AssistenteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Só encaminha: recebe o JSON, chama o service, devolve o JSON. */
@RestController
@RequestMapping("/assistente")
public class AssistenteController {

    private final AssistenteService assistente;

    public AssistenteController(AssistenteService assistente) {
        this.assistente = assistente;
    }

    @PostMapping
    public Resposta perguntar(@RequestBody Pergunta pergunta) {
        //Operador ternário: se conversa veio nula, usa "padrao". Senão, usa o que veio.
        String conversa = pergunta.conversa() != null ? pergunta.conversa() : "padrao";
        return new Resposta(assistente.perguntar(conversa, pergunta.texto()));
    }
}

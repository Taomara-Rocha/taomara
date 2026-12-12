package br.com.elastech.assistente.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Component
public class Ferramentas {

    @Tool(description = "Devolve a data e a hora de agora, no horário de Brasília")
    public String dataEHoraDeAgora() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("EEEE, dd/MM/yyyy, HH:mm", Locale.of("pt", "BR"));
        return LocalDateTime.now(ZoneId.of("America/Sao_Paulo")).format(formato);
    }
}
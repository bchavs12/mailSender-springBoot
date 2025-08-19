package com.bksystem.mailsender.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AssistenciaEmailDto {
    private String seguradoNome;
    private String seguradoNomeSocial;
    private String servico;
    private String dadosItem;
    private String descricaoAssistencia;
    private String declaranteNome;
    private String declaranteNomeSocial;
    private String declaranteTelefone;
    private String declaranteEmail;
}
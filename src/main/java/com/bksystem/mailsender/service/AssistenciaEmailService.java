package com.bksystem.mailsender.service;

import com.bksystem.mailsender.dto.AssistenciaEmailDto;
import com.bksystem.mailsender.entity.Assistencia;
import org.springframework.stereotype.Service;

@Service
public class AssistenciaEmailService {

    public AssistenciaEmailDto montarEmail(Assistencia assistencia) {
        return AssistenciaEmailDto.builder()
                .seguradoNome(assistencia.getSeguradoNome())
                .seguradoNomeSocial(assistencia.getSeguradoNomeSocial())
                .servico(assistencia.getServico())
                .dadosItem(assistencia.getItemSegurado() != null ? assistencia.getItemSegurado().getDescricaoItem() : "Não Informado")
                .descricaoAssistencia(assistencia.getDescricao())
                .declaranteNome(assistencia.getDeclaranteNome())
                .declaranteNomeSocial(assistencia.getDeclaranteNomeSocial())
                .declaranteTelefone(assistencia.getDeclaranteTelefone())
                .declaranteEmail(assistencia.getDeclaranteEmail())
                .build();
    }

}
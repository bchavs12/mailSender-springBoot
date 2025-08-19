package com.bksystem.mailsender.controller;

import com.bksystem.mailsender.dto.AssistenciaEmailDto;
import com.bksystem.mailsender.entity.Assistencia;
import com.bksystem.mailsender.service.AssistenciaEmailService;
import com.bksystem.mailsender.service.EmailTemplateService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assistencias")
@RequiredArgsConstructor
public class AssistenciaController {

    private final AssistenciaEmailService assistenciaEmailService;
    private final EmailTemplateService emailTemplateService;

    @PostMapping("/{id}/enviar-email")
    public String enviarEmail(@PathVariable Long id,
                              @RequestBody Assistencia assistencia) throws MessagingException {
        AssistenciaEmailDto dto = assistenciaEmailService.montarEmail(assistencia);
        emailTemplateService.enviarEmail(dto, "assistencia_template", "testchaves699@gmail.com");
        return "E-mail enviado com sucesso!";
    }

}
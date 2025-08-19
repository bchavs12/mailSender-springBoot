package com.bksystem.mailsender.service;

import com.bksystem.mailsender.dto.AssistenciaEmailDto;
import com.bksystem.mailsender.entity.EmailTemplate;
import com.bksystem.mailsender.repository.EmailTemplateRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EmailTemplateService {
    private final JavaMailSender javaMailSender;
    private final EmailTemplateRepository templateRepository;

    public void enviarEmail(AssistenciaEmailDto dto, String templateNome, String destinatario) throws MessagingException {
        EmailTemplate template = templateRepository.findEmailTemplateByNome(templateNome).orElseThrow(() -> new RuntimeException("Template não encontrado"));

        // Monta placeholders
        Map<String, String> placeholders = mapPlaceholders(dto);

        String conteudoFinal = preencherTemplate(template.getConteudo(), placeholders);

        // Monta e envia e-mail
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setTo(destinatario);
        helper.setSubject("Solicitação de Assistência");
        helper.setText(conteudoFinal, true);

        javaMailSender.send(message);
    }

    private static Map<String, String> mapPlaceholders(AssistenciaEmailDto dto) {
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("seguradoNome", dto.getSeguradoNome());
        placeholders.put("seguradoNomeSocial", dto.getSeguradoNomeSocial());
        placeholders.put("servico", dto.getServico());
        placeholders.put("dadosItem", dto.getDadosItem());
        placeholders.put("descricaoAssistencia", dto.getDescricaoAssistencia());
        placeholders.put("declaranteNome", dto.getDeclaranteNome());
        placeholders.put("declaranteNomeSocial", dto.getDeclaranteNomeSocial());
        placeholders.put("declaranteTelefone", dto.getDeclaranteTelefone());
        placeholders.put("declaranteEmail", dto.getDeclaranteEmail());
        return placeholders;
    }

    private String preencherTemplate(String template, Map<String, String> placeholders) {
        String result = template;
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            result = result.replace("{" + entry.getKey() + "}", entry.getValue() != null ? entry.getValue() : "");
        }
        return result;
    }

}
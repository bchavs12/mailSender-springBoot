package com.bksystem.mailsender.repository;

import com.bksystem.mailsender.entity.EmailTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmailTemplateRepository extends JpaRepository<EmailTemplate, Long> {
    Optional<EmailTemplate> findEmailTemplateByNome(String nomeTemplate);
}
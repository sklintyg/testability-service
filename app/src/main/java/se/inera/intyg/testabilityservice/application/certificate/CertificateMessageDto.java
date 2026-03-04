package se.inera.intyg.testabilityservice.application.certificate;

import java.time.LocalDate;

public record CertificateMessageDto(
        String key,
        String messageId,
        String reference,
        String subject,
        String content,
        String author,
        LocalDate created,
        LocalDate modified,
        LocalDate sent,
        LocalDate forwarded,
        String messageTypeKey,
        String messageStatusKey,
        LocalDate lastDateToReply,
        String authoredByStaffKey,
        String certificateKey
    ){}
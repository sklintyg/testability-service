package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Base DTO for SendMessageToCare SOAP request.
 * Represents a message sent to healthcare regarding a certificate.
 * <p>
 * Message type is determined by the 'amne' (subject) field:
 * - AVSTMN: Inquiry/Question
 * - PAMIN: Reminder
 * - KOMPLT: Completion/Supplementary request
 * - SVARFRAGEREFERENS: Answer to inquiry
 * - KONTKT: Contact
 * - OVRIGT: Other
 */
public record SendMessageToCareDto(
        // ========== Required Fields ==========
        String meddelandeId,                    // Unique message ID (UUID)
        LocalDateTime skickatTidpunkt,          // Timestamp when sent
        IntygIdDto intygsId,                    // Certificate ID
        PersonIdDto patientPersonId,            // Patient ID
        String logiskAdressMottagare,           // Recipient logical address (HSA ID)
        AmnesKodDto amne,                       // Message type/topic
        String meddelande,                      // Message body text
        SkickatAvDto skickatAv,                 // Sender information

        // ========== Optional Common Fields ==========
        String referensId,                      // External reference ID
        String rubrik,                          // Subject/title

        // ========== Conditional Fields (Based on Message Type) ==========
        LocalDate sistaDatumForSvar,            // Deadline for response (AVSTMN, SVARFRAGEREFERENS)
        String paminnelseMeddelandeId,          // ID of original message (PAMIN only)
        List<KompletteringDto> komplettering,  // Completion requests (KOMPLT only, repeatable)
        MeddelandeReferensDto svarPa            // Reference to original inquiry (SVARFRAGEREFERENS only)
) {
    public SendMessageToCareDto {
        // Ensure komplettering is an empty list if null
        if (komplettering == null) {
            komplettering = List.of();
        }
    }
}


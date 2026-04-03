package se.inera.intyg.testabilityservice.application.certificate.soap;

import se.inera.intyg.testabilityservice.application.certificate.soap.Dto.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Fluent builder for constructing SendMessageToCareDto objects.
 * <p>
 * Provides a more readable alternative to direct record construction.
 * All fields have sensible defaults where possible.
 * <p>
 * Example:
 * String xml = new SendMessageToCareBuilder()
 * .withInquiry("Diagnosis clarification needed")
 * .withCertificateId("TSTNMT2321000156-105F", "12345")
 * .withPatientId("194011306125")
 * .withRecipient("TSTNMT2321000156-1004")
 * .withDeadline(LocalDate.now().plusDays(14))
 * .toSoapXml("T_SERVICES_SE165565594230-105M");
 */
public class SendMessageToCareBuilder {

    private String meddelandeId = UUID.randomUUID().toString();
    private LocalDateTime skickatTidpunkt = LocalDateTime.now();
    private String intygsIdRoot = "";
    private String intygsIdExtension = "";
    private String patientIdExtension = "";
    private String logiskAdressMottagare = "";
    private String amneCode = "";
    private String amneDisplayName = "";
    private String meddelande = "";
    private String rubrik = "";
    private String referensId = null;
    private LocalDate sistaDatumForSvar = null;
    private String paminnelseMeddelandeId = null;
    private List<KompletteringDto> komplettering = new ArrayList<>();
    private MeddelandeReferensDto svarPa = null;
    private List<String> kontaktInfo = new ArrayList<>();

    // ===== Core Message Type Builders =====

    /**
     * Create an INQUIRY (AVSTMN) message.
     */
    public SendMessageToCareBuilder withInquiry(String message) {
        this.amneCode = "AVSTMN";
        this.amneDisplayName = "Inquiry";
        this.meddelande = message;
        return this;
    }

    /**
     * Create a REMINDER (PAMIN) message.
     */
    public SendMessageToCareBuilder withReminder(String originalMessageId, String message) {
        this.amneCode = "PAMIN";
        this.amneDisplayName = "Reminder";
        this.paminnelseMeddelandeId = originalMessageId;
        this.meddelande = message;
        return this;
    }

    /**
     * Create a COMPLETION REQUEST (KOMPLT) message.
     */
    public SendMessageToCareBuilder withCompletion(String message) {
        this.amneCode = "KOMPLT";
        this.amneDisplayName = "Completion Request";
        this.meddelande = message;
        return this;
    }

    /**
     * Create an ANSWER/REPLY (SVARFRAGEREFERENS) message.
     */
    public SendMessageToCareBuilder withReply(String originalInquiryId, String message) {
        this.amneCode = "SVARFRAGEREFERENS";
        this.amneDisplayName = "Answer to Inquiry";
        this.svarPa = new MeddelandeReferensDto(originalInquiryId);
        this.meddelande = message;
        return this;
    }

    /**
     * Create a CONTACT (KONTKT) message.
     */
    public SendMessageToCareBuilder withContact(String message) {
        this.amneCode = "KONTKT";
        this.amneDisplayName = "Contact";
        this.meddelande = message;
        return this;
    }

    /**
     * Create an OTHER (OVRIGT) message.
     */
    public SendMessageToCareBuilder withOther(String message) {
        this.amneCode = "OVRIGT";
        this.amneDisplayName = "Other";
        this.meddelande = message;
        return this;
    }

    // ===== Certificate/Patient Info =====

    public SendMessageToCareBuilder withCertificateId(String root, String extension) {
        this.intygsIdRoot = root;
        this.intygsIdExtension = extension;
        return this;
    }

    public SendMessageToCareBuilder withPatientId(String extension) {
        this.patientIdExtension = extension;
        return this;
    }

    public SendMessageToCareBuilder withRecipient(String hsaId) {
        this.logiskAdressMottagare = hsaId;
        return this;
    }

    // ===== Optional Fields =====

    public SendMessageToCareBuilder withSubject(String rubrik) {
        this.rubrik = rubrik;
        return this;
    }

    public SendMessageToCareBuilder withReferenceId(String referensId) {
        this.referensId = referensId;
        return this;
    }

    public SendMessageToCareBuilder withDeadline(LocalDate deadline) {
        this.sistaDatumForSvar = deadline;
        return this;
    }

    public SendMessageToCareBuilder withMessageId(String meddelandeId) {
        this.meddelandeId = meddelandeId;
        return this;
    }

    public SendMessageToCareBuilder withSentTime(LocalDateTime timestamp) {
        this.skickatTidpunkt = timestamp;
        return this;
    }

    // ===== Sender Info =====

    // If at a later point more sender organizations need to be added
    public SendMessageToCareBuilder withSender(String partCode, String displayName) {
        return this;
    }

    public SendMessageToCareBuilder withContactInfo(String... contacts) {
        for (String contact : contacts) {
            this.kontaktInfo.add(contact);
        }
        return this;
    }

    // ===== Completion Items (KOMPLT only) =====

    public SendMessageToCareBuilder addCompletion(String frageId, String text) {
        return addCompletion(frageId, null, text);
    }

    public SendMessageToCareBuilder addCompletion(String frageId, Integer instans, String text) {
        this.komplettering.add(new KompletteringDto(frageId, instans, text));
        return this;
    }

    // ===== Build =====

    /**
     * Build the SendMessageToCareDto object.
     */
    public SendMessageToCareDto build() {
        validate();
        return new SendMessageToCareDto(
                meddelandeId,
                skickatTidpunkt,
                new IntygIdDto(intygsIdRoot, intygsIdExtension),
                new PersonIdDto(patientIdExtension),
                logiskAdressMottagare,
                new AmnesKodDto(amneCode, amneDisplayName),
                meddelande,
                new SkickatAvDto(
                        new PartKodDto(),
                        kontaktInfo
                ),
                referensId,
                rubrik.isBlank() ? null : rubrik,
                sistaDatumForSvar,
                paminnelseMeddelandeId,
                komplettering.isEmpty() ? null : komplettering,
                svarPa
        );
    }

    /**
     * Build and convert to SOAP/XML in one step.
     */
    public String toSoapXml(String recipientHsaId) {
        return SendMessageToCareMarshaller.toSoapXml(build(), recipientHsaId);
    }

    /**
     * Build, convert to SOAP/XML, and print to stdout.
     */
    public void printSoapXml(String recipientHsaId) {
        System.out.println(toSoapXml(recipientHsaId));
    }

    // ===== Validation =====

    private void validate() {
        if (amneCode == null || amneCode.isBlank()) {
            throw new IllegalArgumentException("Message type (amne) must be set using withInquiry, withReminder, etc.");
        }
        if (meddelande == null || meddelande.isBlank()) {
            throw new IllegalArgumentException("Message body (meddelande) is required");
        }
        if (intygsIdRoot == null || intygsIdRoot.isBlank()) {
            throw new IllegalArgumentException("Certificate ID root is required");
        }
        if (intygsIdExtension == null || intygsIdExtension.isBlank()) {
            throw new IllegalArgumentException("Certificate ID extension is required");
        }
        if (patientIdExtension == null || patientIdExtension.isBlank()) {
            throw new IllegalArgumentException("Patient ID extension is required");
        }
        if (logiskAdressMottagare == null || logiskAdressMottagare.isBlank()) {
            throw new IllegalArgumentException("Recipient HSA ID (logiskAdressMottagare) is required");
        }
    }
}


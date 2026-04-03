package se.inera.intyg.testabilityservice.application.certificate.soap;

import se.inera.intyg.testabilityservice.application.certificate.soap.Dto.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * SOAP Message Builder Examples and Quick Reference.
 * <p>
 * This class demonstrates how to construct SendMessageToCareDto objects
 * for different message types and convert them to SOAP/XML format.
 */
public class SendMessageToCareExamples {

    /**
     * Example 1: Build an INQUIRY (AVSTMN) message
     * - Question from recipient to healthcare provider
     * - Expects a response by sistaDatumForSvar
     */
    public static SendMessageToCareDto buildInquiryMessage() {
        return new SendMessageToCareDto(
                /* meddelandeId */ UUID.randomUUID().toString(),
                /* skickatTidpunkt */ LocalDateTime.now(),
                /* intygsId */ new IntygIdDto(
                "TSTNMT2321000156-105F",
                "12345"
        ),
                /* patientPersonId */ new PersonIdDto(
                "1.2.752.129.2.1.3.1",  // Swedish citizen OID
                "194011306125"          // 12-digit Swedish ID
        ),
                /* logiskAdressMottagare */ "TSTNMT2321000156-1004",
                /* amne */ new AmnesKodDto("AVSTMN", "Inquiry"),
                /* meddelande */ "Please clarify the diagnosis in this certificate.",
                /* skickatAv */ new SkickatAvDto(
                new PartKodDto()
        ),
                // ===== Optional Fields =====
                /* referensId */ null,
                /* rubrik */ "Diagnosis Clarification Needed",
                /* sistaDatumForSvar */ LocalDate.now().plusDays(14),
                /* paminnelseMeddelandeId */ null,
                /* komplettering */ null,
                /* svarPa */ null
        );
    }

    /**
     * Example 2: Build a REMINDER (PAMIN) message
     * - Follow-up to a previous inquiry
     * - Must reference the original inquiry's meddelandeId
     */
    public static SendMessageToCareDto buildReminderMessage(String originalMessageId) {
        return new SendMessageToCareDto(
                /* meddelandeId */ UUID.randomUUID().toString(),
                /* skickatTidpunkt */ LocalDateTime.now(),
                /* intygsId */ new IntygIdDto(
                "TSTNMT2321000156-105F",
                "12345"
        ),
                /* patientPersonId */ new PersonIdDto(
                "1.2.752.129.2.1.3.1",
                "194011306125"
        ),
                /* logiskAdressMottagare */ "TSTNMT2321000156-1004",
                /* amne */ new AmnesKodDto("PAMIN", "Reminder"),
                /* meddelande */ "This is a reminder regarding the previous inquiry.",
                /* skickatAv */ new SkickatAvDto(
                new PartKodDto()
        ),
                /* referensId */ null,
                /* rubrik */ "Reminder: Awaiting Response",
                /* sistaDatumForSvar */ null,  // Reminders don't set new deadline
                /* paminnelseMeddelandeId */ originalMessageId,  // ID being reminded about
                /* komplettering */ null,
                /* svarPa */ null
        );
    }

    /**
     * Example 3: Build a COMPLETION/SUPPLEMENTARY REQUEST (KOMPLT) message
     * - Request specific fields or clarifications in the certificate
     * - Can reference multiple questions/sub-questions
     * - komplettering list can have multiple entries
     */
    public static SendMessageToCareDto buildCompletionMessage() {
        return new SendMessageToCareDto(
                /* meddelandeId */ UUID.randomUUID().toString(),
                /* skickatTidpunkt */ LocalDateTime.now(),
                /* intygsId */ new IntygIdDto(
                "TSTNMT2321000156-105F",
                "12345"
        ),
                /* patientPersonId */ new PersonIdDto(
                "1.2.752.129.2.1.3.1",
                "194011306125"
        ),
                /* logiskAdressMottagare */ "TSTNMT2321000156-1004",
                /* amne */ new AmnesKodDto("KOMPLT", "Completion Request"),
                /* meddelande */ "We need clarification on the following items:",
                /* skickatAv */ new SkickatAvDto(
                new PartKodDto()
        ),
                /* referensId */ null,
                /* rubrik */ "Completion Request",
                /* sistaDatumForSvar */ LocalDate.now().plusDays(7),
                /* paminnelseMeddelandeId */ null,
                /* komplettering */ List.of(
                new KompletteringDto(
                        "6.2",
                        null,
                        "Please provide more details about work environment"
                ),
                new KompletteringDto(
                        "8.1",
                        2,
                        "Update instance 2 with current information"
                ),
                new KompletteringDto(
                        "4.3",
                        null,
                        "Add missing medication details"
                )
        ),
                /* svarPa */ null
        );
    }

    /**
     * Example 4: Build a REPLY/ANSWER (SVARFRAGEREFERENS) message
     * - Response to a previous inquiry
     * - Must reference the original inquiry via svarPa
     */
    public static SendMessageToCareDto buildReplyMessage(String originalInquiryId) {
        return new SendMessageToCareDto(
                /* meddelandeId */ UUID.randomUUID().toString(),
                /* skickatTidpunkt */ LocalDateTime.now(),
                /* intygsId */ new IntygIdDto(
                "TSTNMT2321000156-105F",
                "12345"
        ),
                /* patientPersonId */ new PersonIdDto(
                "1.2.752.129.2.1.3.1",
                "194011306125"
        ),
                /* logiskAdressMottagare */ "TSTNMT2321000156-1004",
                /* amne */ new AmnesKodDto("SVARFRAGEREFERENS", "Answer to Inquiry"),
                /* meddelande */ "The diagnosis is acute myocardial infarction (I21.9) as documented in hospital records.",
                /* skickatAv */ new SkickatAvDto(
                new PartKodDto()
        ),
                /* referensId */ null,
                /* rubrik */ "Answer to Your Inquiry",
                /* sistaDatumForSvar */ null,
                /* paminnelseMeddelandeId */ null,
                /* komplettering */ null,
                /* svarPa */ new MeddelandeReferensDto(originalInquiryId)
        );
    }

    /**
     * Example 5: Convert a message DTO to SOAP/XML string
     */
    public static void printSoapExample() {
        SendMessageToCareDto message = buildInquiryMessage();
        String soapXml = SendMessageToCareMarshaller.toSoapXml(
                message,
                "T_SERVICES_SE165565594230-105M"  // Recipient HSA ID
        );
        System.out.println(soapXml);
    }

    /**
     * Quick Reference: Message Type Fields
     *
     * AVSTMN (Inquiry):
     *   - Required: amne.code="AVSTMN"
     *   - Use: sistaDatumForSvar (deadline for response)
     *   - Skip: paminnelseMeddelandeId, komplettering, svarPa
     *
     * PAMIN (Reminder):
     *   - Required: amne.code="PAMIN", paminnelseMeddelandeId
     *   - Skip: sistaDatumForSvar, komplettering, svarPa
     *
     * KOMPLT (Completion):
     *   - Required: amne.code="KOMPLT", komplettering list
     *   - Use: sistaDatumForSvar (new deadline)
     *   - Skip: paminnelseMeddelandeId, svarPa
     *
     * SVARFRAGEREFERENS (Answer):
     *   - Required: amne.code="SVARFRAGEREFERENS", svarPa
     *   - Skip: paminnelseMeddelandeId, komplettering, sistaDatumForSvar
     *
     * KONTKT (Contact):
     *   - Required: amne.code="KONTKT"
     *   - Use: Like AVSTMN but for general contact
     *
     * OVRIGT (Other):
     *   - Required: amne.code="OVRIGT"
     *   - Use: Generic messages
     */
}


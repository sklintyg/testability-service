package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare;

import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.PartKodDto;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.SendMessageToCareDto;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.SkickatAvDto;

import java.util.UUID;

/**
 * Enriches/corrects SendMessageToCareDto by applying backend-controlled field values.
 * <p>
 * This service enforces that certain fields must always have specific values,
 * regardless of what the frontend sends. This prevents malicious or accidental
 * modifications to security-sensitive fields.
 * <p>
 * Currently controlled fields:
 * - meddelandeId: Generated (UUID v4) if empty, kept as-is if provided
 * - skickatAv.part: Always set to FKASSA (Försäkringskassan)
 * <p>
 * Example usage:
 * SendMessageToCareDto incoming = ...; // from frontend
 * SendMessageToCareDto enriched = SendMessageToCareEnricher.enrich(incoming);
 * String soapXml = SendMessageToCareMarshaller.toSoapXml(enriched, recipient);
 */
public class SendMessageToCareEnricher {

    /**
     * Enrich the incoming DTO by applying backend-controlled field values.
     * The returned DTO is a corrected version suitable for marshalling.
     *
     * @param incomingDto The DTO received from frontend
     * @return A new DTO with backend-controlled fields corrected
     */
    public static SendMessageToCareDto enrich(SendMessageToCareDto incomingDto) {
        // Generate or preserve meddelandeId
        String meddelandeId = generateOrPreserveMeddelandeId(incomingDto.meddelandeId());
        
        // Create corrected skickatAv with proper part (ignoring what frontend sent)
        // PartKodDto() constructor automatically sets the correct fixed values
        SkickatAvDto fixedSkickatAv = new SkickatAvDto(
                new PartKodDto(),
                incomingDto.skickatAv().kontaktInfo()
        );

        // Reconstruct the DTO with corrected values
        return new SendMessageToCareDto(
                meddelandeId,  // <-- Server-generated UUID if empty, or kept as provided
                incomingDto.skickatTidpunkt(),
                incomingDto.intygsId(),
                incomingDto.patientPersonId(),
                incomingDto.logiskAdressMottagare(),
                incomingDto.amne(),
                incomingDto.meddelande(),
                fixedSkickatAv,  // <-- Set by server as Försäkringskassan
                incomingDto.referensId(),
                incomingDto.rubrik(),
                incomingDto.sistaDatumForSvar(),
                incomingDto.paminnelseMeddelandeId(),
                incomingDto.komplettering(),
                incomingDto.svarPa()
        );
    }

    /**
     * Generate a new UUID (v4) if meddelandeId is empty/null, otherwise preserve the provided value.
     * <p>
     * UUID v4 is completely random and cryptographically secure, making it ideal for message IDs.
     * Format: xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx (36 characters)
     *
     * @param providedMeddelandeId The meddelandeId from frontend (may be null or empty)
     * @return Generated UUID if input was empty, otherwise the provided ID
     */
    private static String generateOrPreserveMeddelandeId(String providedMeddelandeId) {
        // If provided ID is null or blank, generate a new UUID
        if (providedMeddelandeId == null || providedMeddelandeId.isBlank()) {
            return UUID.randomUUID().toString();
        }
        
        // Otherwise, keep the provided ID as-is
        return providedMeddelandeId;
    }
}




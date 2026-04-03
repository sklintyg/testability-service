package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare;

import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.PartKodDto;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.SendMessageToCareDto;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.SkickatAvDto;

/**
 * Enriches/corrects SendMessageToCareDto by applying backend-controlled field values.
 *
 * This service enforces that certain fields must always have specific values,
 * regardless of what the frontend sends. This prevents malicious or accidental
 * modifications to security-sensitive fields.
 *
 * Currently controlled fields:
 * - skickatAv.part: Always set to FKASSA (Försäkringskassan)
 *
 * Example usage:
 *   SendMessageToCareDto incoming = ...; // from frontend
 *   SendMessageToCareDto enriched = SendMessageToCareEnricher.enrich(incoming);
 *   String soapXml = SendMessageToCareMarshaller.toSoapXml(enriched, recipient);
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
        // Create corrected skickatAv with proper part (ignoring what frontend sent)
        SkickatAvDto correctedSkickatAv = new SkickatAvDto(
                new PartKodDto("FKASSA", "Försäkringskassan"),
                incomingDto.skickatAv().kontaktInfo()
        );

        // Reconstruct the DTO with corrected values
        return new SendMessageToCareDto(
                incomingDto.meddelandeId(),
                incomingDto.skickatTidpunkt(),
                incomingDto.intygsId(),
                incomingDto.patientPersonId(),
                incomingDto.logiskAdressMottagare(),
                incomingDto.amne(),
                incomingDto.meddelande(),
                correctedSkickatAv,  // <-- Corrected
                incomingDto.referensId(),
                incomingDto.rubrik(),
                incomingDto.sistaDatumForSvar(),
                incomingDto.paminnelseMeddelandeId(),
                incomingDto.komplettering(),
                incomingDto.svarPa()
        );
    }
}


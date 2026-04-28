package se.inera.intyg.testabilityservice.application.Message;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.SendMessageToCareDto;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.JaxbSoapMarshaller;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.SendMessageToCareEnricher;

import java.util.Map;

/**
 * REST Controller for message operations.
 * <p>
 * Accepts SendMessageToCareDto input from REST clients and marshals to SOAP/XML
 * using JAXB and Jakarta XML Binding standard.
 */
@RestController
@RequestMapping("/v1/message")
public class MessageController {

    /**
     * Send a message to healthcare care system.
     * <p>
     * Accepts a SendMessageToCareDto, enriches it with backend-controlled values,
     * and converts to SOAP 1.1 XML format using JAXB marshalling.
     *
     * @param payload The message payload from REST request
     * @return Response containing messageId and generated SOAP XML
     */
    @PostMapping
    public ResponseEntity<Map<String, String>> sendMessage(@RequestBody SendMessageToCareDto payload) {
        // Enrich payload with backend-controlled field values
        SendMessageToCareDto enrichedPayload = SendMessageToCareEnricher.enrich(payload);

        // Marshal to SOAP/XML using JAXB (replaces manual string building)
        final String soapXml = JaxbSoapMarshaller.toSoapXml(enrichedPayload, enrichedPayload.logiskAdressMottagare());

        System.out.println("Received message payload for meddelandeId: " + enrichedPayload.meddelandeId());
        System.out.println(soapXml);

        return ResponseEntity.ok(Map.of(
                "messageId", enrichedPayload.meddelandeId(),
                "soapXml", soapXml
        ));
    }

    @PostMapping("/xml")
    public ResponseEntity<String> sendMessageToCare(@RequestBody SendMessageToCareDto payload) {

        SendMessageToCareDto enrichedPayload = SendMessageToCareEnricher.enrich(payload);

        final String soapXml = JaxbSoapMarshaller.toSoapXml(enrichedPayload, enrichedPayload.logiskAdressMottagare());

        System.out.println("Received message payload for meddelandeId: " + payload.meddelandeId());

        return ResponseEntity.ok(soapXml);
    }
}

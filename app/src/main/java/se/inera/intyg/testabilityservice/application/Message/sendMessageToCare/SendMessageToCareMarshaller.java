package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare;

import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.KompletteringDto;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.SendMessageToCareDto;

import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Marshals SendMessageToCareDto objects to valid SOAP/XML format.
 * <p>
 * Produces a complete SOAP 1.1 envelope with:
 * - Proper namespace declarations
 * - Header containing LogicalAddress
 * - Body containing SendMessageToCare element with all message fields
 * <p>
 * Example usage:
 * String soapXml = SendMessageToCareMarshaller.toSoapXml(messageDto, recipientHsaId);
 */
public class SendMessageToCareMarshaller {

    private static final String SOAP_ENVELOPE_NS = "http://schemas.xmlsoap.org/soap/envelope/";
    private static final String ITR_NS = "urn:riv:itintegration:registry:1";
    private static final String RESPONDER_NS = "urn:riv:clinicalprocess:healthcond:certificate:SendMessageToCareResponder:2";
    private static final String TYPES_NS = "urn:riv:clinicalprocess:healthcond:certificate:types:3";
    private static final String CORE_NS = "urn:riv:clinicalprocess:healthcond:certificate:3";

    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Convert a SendMessageToCareDto to a complete SOAP/XML envelope string.
     *
     * @param message        The message DTO
     * @param logicalAddress The recipient's HSA ID (goes in SOAP header)
     * @return XML string representing the complete SOAP envelope
     * @throws IllegalArgumentException if required fields are missing
     */
    public static String toSoapXml(SendMessageToCareDto message, String logicalAddress) {
        Objects.requireNonNull(message, "message cannot be null");
        Objects.requireNonNull(logicalAddress, "logicalAddress cannot be null");
        validateRequired(message);

        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<soapenv:Envelope\n");
        xml.append("  xmlns:soapenv=\"").append(SOAP_ENVELOPE_NS).append("\"\n");
        xml.append("  xmlns:urn=\"").append(ITR_NS).append("\"\n");
        xml.append("  xmlns:urn1=\"").append(RESPONDER_NS).append("\"\n");
        xml.append("  xmlns:urn2=\"").append(TYPES_NS).append("\"\n");
        xml.append("  xmlns:urn3=\"").append(CORE_NS).append("\">\n");

        // SOAP Header
        xml.append("  <soapenv:Header>\n");
        xml.append("    <urn:LogicalAddress>").append(escapeXml(logicalAddress)).append("</urn:LogicalAddress>\n");
        xml.append("  </soapenv:Header>\n");

        // SOAP Body
        xml.append("  <soapenv:Body>\n");
        xml.append("    <urn1:SendMessageToCare>\n");

        // Required fields
        xml.append("      <urn1:meddelande-id>").append(escapeXml(message.meddelandeId())).append("</urn1:meddelande-id>\n");

        // Optional referens-id
        if (message.referensId() != null && !message.referensId().isBlank()) {
            xml.append("      <urn1:referens-id>").append(escapeXml(message.referensId())).append("</urn1:referens-id>\n");
        }

        xml.append("      <urn1:skickatTidpunkt>").append(message.skickatTidpunkt().format(TIMESTAMP_FORMATTER)).append("</urn1:skickatTidpunkt>\n");

        // intygs-id
        xml.append("      <urn1:intygs-id>\n");
        xml.append("        <urn2:root>").append(escapeXml(message.intygsId().root())).append("</urn2:root>\n");
        xml.append("        <urn2:extension>").append(escapeXml(message.intygsId().extension())).append("</urn2:extension>\n");
        xml.append("      </urn1:intygs-id>\n");

        // patientPerson-id
        xml.append("      <urn1:patientPerson-id>\n");
        xml.append("        <urn2:root>").append(escapeXml(message.patientPersonId().root())).append("</urn2:root>\n");
        xml.append("        <urn2:extension>").append(escapeXml(message.patientPersonId().extension())).append("</urn2:extension>\n");
        xml.append("      </urn1:patientPerson-id>\n");

        xml.append("      <urn1:logiskAdressMottagare>").append(escapeXml(message.logiskAdressMottagare())).append("</urn1:logiskAdressMottagare>\n");

        // amne
        xml.append("      <urn1:amne>\n");
        xml.append("        <urn2:code>").append(escapeXml(message.amne().code())).append("</urn2:code>\n");
        xml.append("        <urn2:codeSystem>").append(escapeXml(message.amne().codeSystem())).append("</urn2:codeSystem>\n");
        if (message.amne().displayName() != null && !message.amne().displayName().isBlank()) {
            xml.append("        <urn2:displayName>").append(escapeXml(message.amne().displayName())).append("</urn2:displayName>\n");
        }
        xml.append("      </urn1:amne>\n");

        // Optional rubrik
        if (message.rubrik() != null && !message.rubrik().isBlank()) {
            xml.append("      <urn1:rubrik>").append(escapeXml(message.rubrik())).append("</urn1:rubrik>\n");
        }

        xml.append("      <urn1:meddelande>").append(escapeXml(message.meddelande())).append("</urn1:meddelande>\n");

        // Optional paminnelseMeddelande-id (PAMIN only)
        if (message.paminnelseMeddelandeId() != null && !message.paminnelseMeddelandeId().isBlank()) {
            xml.append("      <urn1:paminnelseMeddelande-id>").append(escapeXml(message.paminnelseMeddelandeId())).append("</urn1:paminnelseMeddelande-id>\n");
        }

        // Optional svarPa (SVARFRAGEREFERENS only)
        if (message.svarPa() != null) {
            xml.append("      <urn1:svarPa>\n");
            xml.append("        <urn3:meddelande-id>").append(escapeXml(message.svarPa().meddelandeId())).append("</urn3:meddelande-id>\n");
            if (message.svarPa().referensId() != null && !message.svarPa().referensId().isBlank()) {
                xml.append("        <urn3:referens-id>").append(escapeXml(message.svarPa().referensId())).append("</urn3:referens-id>\n");
            }
            xml.append("      </urn1:svarPa>\n");
        }

        // skickatAv (required)
        xml.append("      <urn1:skickatAv>\n");
        xml.append("        <urn1:part>\n");
        xml.append("          <urn2:code>").append(escapeXml(message.skickatAv().part().code())).append("</urn2:code>\n");
        xml.append("          <urn2:codeSystem>").append(escapeXml(message.skickatAv().part().codeSystem())).append("</urn2:codeSystem>\n");
        if (message.skickatAv().part().displayName() != null && !message.skickatAv().part().displayName().isBlank()) {
            xml.append("          <urn2:displayName>").append(escapeXml(message.skickatAv().part().displayName())).append("</urn2:displayName>\n");
        }
        xml.append("        </urn1:part>\n");
        if (message.skickatAv().kontaktInfo() != null && !message.skickatAv().kontaktInfo().isEmpty()) {
            for (String kontakt : message.skickatAv().kontaktInfo()) {
                xml.append("        <urn1:kontaktInfo>").append(escapeXml(kontakt)).append("</urn1:kontaktInfo>\n");
            }
        }
        xml.append("      </urn1:skickatAv>\n");

        // Optional komplettering (KOMPLT only, repeatable)
        if (message.komplettering() != null && !message.komplettering().isEmpty()) {
            for (KompletteringDto k : message.komplettering()) {
                xml.append("      <urn1:komplettering>\n");
                xml.append("        <urn3:frage-id>").append(escapeXml(k.frageId())).append("</urn3:frage-id>\n");
                if (k.instans() != null) {
                    xml.append("        <urn1:instans>").append(k.instans()).append("</urn1:instans>\n");
                }
                xml.append("        <urn1:text>").append(escapeXml(k.text())).append("</urn1:text>\n");
                xml.append("      </urn1:komplettering>\n");
            }
        }

        // Optional sistaDatumForSvar (inquiries expecting response)
        if (message.sistaDatumForSvar() != null) {
            xml.append("      <urn1:sistaDatumForSvar>").append(message.sistaDatumForSvar().format(DATE_FORMATTER)).append("</urn1:sistaDatumForSvar>\n");
        }

        xml.append("    </urn1:SendMessageToCare>\n");
        xml.append("  </soapenv:Body>\n");
        xml.append("</soapenv:Envelope>\n");

        return xml.toString();
    }

    /**
     * Escape XML special characters to prevent XML injection.
     */
    private static String escapeXml(String text) {
        if (text == null) {
            return "";
        }
        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    /**
     * Validate that all required fields are present.
     */
    private static void validateRequired(SendMessageToCareDto message) {
        if (message.meddelandeId() == null || message.meddelandeId().isBlank()) {
            throw new IllegalArgumentException("meddelandeId is required");
        }
        if (message.skickatTidpunkt() == null) {
            throw new IllegalArgumentException("skickatTidpunkt is required");
        }
        if (message.intygsId() == null) {
            throw new IllegalArgumentException("intygsId is required");
        }
        if (message.patientPersonId() == null) {
            throw new IllegalArgumentException("patientPersonId is required");
        }
        if (message.logiskAdressMottagare() == null || message.logiskAdressMottagare().isBlank()) {
            throw new IllegalArgumentException("logiskAdressMottagare is required");
        }
        if (message.amne() == null) {
            throw new IllegalArgumentException("amne is required");
        }
        if (message.meddelande() == null || message.meddelande().isBlank()) {
            throw new IllegalArgumentException("meddelande is required");
        }
        if (message.skickatAv() == null || message.skickatAv().part() == null) {
            throw new IllegalArgumentException("skickatAv.part is required");
        }
    }
}


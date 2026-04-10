package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare;

import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.SendMessageToCareDto;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.generated.Amneskod;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.generated.IntygId;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.generated.MeddelandeReferens;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.generated.ObjectFactory;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.generated.Part;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.generated.PersonId;
import se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.generated.SendMessageToCareType;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.io.StringWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.GregorianCalendar;
import java.util.Objects;

/**
 * JAXB-based marshaller for SendMessageToCareDto to SOAP XML format.
 * <p>
 * Uses Jakarta XML Binding (JAXB) auto-generated classes from XSD for:
 * - Type-safe object creation
 * - Automatic XML generation
 * - Schema validation
 * - Namespace handling
 * <p>
 * This replaces the manual string-building approach in the original SendMessageToCareMarshaller.
 */
public class JaxbSoapMarshaller {

    private static final JAXBContext JAXB_CONTEXT;

    static {
        try {
            JAXB_CONTEXT = JAXBContext.newInstance(SendMessageToCareType.class);
        } catch (JAXBException e) {
            throw new RuntimeException("Failed to initialize JAXB context for SendMessageToCareType", e);
        }
    }

    /**
     * Convert a SendMessageToCareDto to a complete SOAP 1.1 envelope XML string.
     *
     * @param message        The message DTO
     * @param logicalAddress The recipient's HSA ID (goes in SOAP header)
     * @return XML string representing the complete SOAP 1.1 envelope with header and body
     * @throws IllegalArgumentException if required fields are missing
     * @throws JAXBException            if marshalling fails
     */
    public static String toSoapXml(SendMessageToCareDto message, String logicalAddress) {
        Objects.requireNonNull(message, "message cannot be null");
        Objects.requireNonNull(logicalAddress, "logicalAddress cannot be null");

        // Convert DTO to JAXB type
        SendMessageToCareType soapMessage = dtoToJaxbType(message);

        // Marshal the message body
        String messageBodyXml = marshalToString(soapMessage);

        // Wrap in SOAP envelope with header
        return SoapEnvelopeWrapper.wrapInSoapEnvelope(messageBodyXml, logicalAddress);
    }

    /**
     * Convert a SendMessageToCareDto to a JAXB SendMessageToCareType.
     * This is the key conversion from DTO (REST input) to JAXB type (for marshalling).
     *
     * @param dto The input DTO
     * @return JAXB type ready for marshalling
     */
    private static SendMessageToCareType dtoToJaxbType(SendMessageToCareDto dto) {
        SendMessageToCareType jaxbMessage = new SendMessageToCareType();

        // Required fields
        jaxbMessage.setMeddelandeId(dto.meddelandeId());
        jaxbMessage.setSkickatTidpunkt(localDateTimeToXmlGregorianCalendar(dto.skickatTidpunkt()));
        jaxbMessage.setIntygsId(dtoToIntygId(dto.intygsId()));
        jaxbMessage.setPatientPersonId(dtoToPersonId(dto.patientPersonId()));
        jaxbMessage.setLogiskAdressMottagare(dto.logiskAdressMottagare());
        jaxbMessage.setAmne(dtoToAmneskod(dto.amne()));
        jaxbMessage.setMeddelande(dto.meddelande());
        jaxbMessage.setSkickatAv(dtoToSkickatAv(dto.skickatAv()));

        // Optional fields
        if (dto.referensId() != null && !dto.referensId().isBlank()) {
            jaxbMessage.setReferensId(dto.referensId());
        }

        if (dto.rubrik() != null && !dto.rubrik().isBlank()) {
            jaxbMessage.setRubrik(dto.rubrik());
        }

        if (dto.paminnelseMeddelandeId() != null && !dto.paminnelseMeddelandeId().isBlank()) {
            jaxbMessage.setPaminnelseMeddelandeId(dto.paminnelseMeddelandeId());
        }

        if (dto.svarPa() != null) {
            jaxbMessage.setSvarPa(dtoToMeddelandeReferens(dto.svarPa()));
        }

        if (dto.komplettering() != null && !dto.komplettering().isEmpty()) {
            var kompletteringList = jaxbMessage.getKomplettering();
            dto.komplettering().forEach(k -> {
                var kompItem = new SendMessageToCareType.Komplettering();
                kompItem.setFrageId(k.frageId());
                kompItem.setInstans(k.instans());
                kompItem.setText(k.text());
                kompletteringList.add(kompItem);
            });
        }

        if (dto.sistaDatumForSvar() != null) {
            jaxbMessage.setSistaDatumForSvar(localDateToXmlGregorianCalendar(dto.sistaDatumForSvar()));
        }

        return jaxbMessage;
    }

    /**
     * Convert DTO IntygIdDto to JAXB IntygId.
     */
    private static IntygId dtoToIntygId(se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.IntygIdDto dto) {
        IntygId jaxbIntygId = new IntygId();
        jaxbIntygId.setRoot(dto.root());
        jaxbIntygId.setExtension(dto.extension());
        return jaxbIntygId;
    }

    /**
     * Convert DTO PersonIdDto to JAXB PersonId.
     */
    private static PersonId dtoToPersonId(se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.PersonIdDto dto) {
        PersonId jaxbPersonId = new PersonId();
        jaxbPersonId.setRoot(dto.root());
        jaxbPersonId.setExtension(dto.extension());
        return jaxbPersonId;
    }

    /**
     * Convert DTO AmnesKodDto to JAXB Amneskod.
     */
    private static Amneskod dtoToAmneskod(se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.AmnesKodDto dto) {
        Amneskod jaxbAmne = new Amneskod();
        jaxbAmne.setCode(dto.code());
        jaxbAmne.setCodeSystem(dto.codeSystem());
        if (dto.displayName() != null && !dto.displayName().isBlank()) {
            jaxbAmne.setDisplayName(dto.displayName());
        }
        return jaxbAmne;
    }

    /**
     * Convert DTO MeddelandeReferensDto to JAXB MeddelandeReferens.
     */
    private static MeddelandeReferens dtoToMeddelandeReferens(se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.MeddelandeReferensDto dto) {
        MeddelandeReferens jaxbRef = new MeddelandeReferens();
        jaxbRef.setMeddelandeId(dto.meddelandeId());
        if (dto.referensId() != null && !dto.referensId().isBlank()) {
            jaxbRef.setReferensId(dto.referensId());
        }
        return jaxbRef;
    }

    /**
     * Convert DTO SkickatAvDto to JAXB SendMessageToCareType.SkickatAv.
     */
    private static SendMessageToCareType.SkickatAv dtoToSkickatAv(se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto.SkickatAvDto dto) {
        SendMessageToCareType.SkickatAv jaxbSkickatAv = new SendMessageToCareType.SkickatAv();

        // Set Part
        Part jaxbPart = new Part();
        jaxbPart.setCode(dto.part().code());
        jaxbPart.setCodeSystem(dto.part().codeSystem());
        if (dto.part().displayName() != null && !dto.part().displayName().isBlank()) {
            jaxbPart.setDisplayName(dto.part().displayName());
        }
        jaxbSkickatAv.setPart(jaxbPart);

        // Set kontaktInfo
        if (dto.kontaktInfo() != null && !dto.kontaktInfo().isEmpty()) {
            jaxbSkickatAv.getKontaktInfo().addAll(dto.kontaktInfo());
        }

        return jaxbSkickatAv;
    }

    /**
     * Marshal a JAXB object to XML string.
     * Uses JAXB marshaller for automatic XML generation with proper formatting.
     * <p>
     * Note: SendMessageToCareType doesn't have @XmlRootElement, so we use ObjectFactory
     * to wrap it in a JAXBElement which provides the root element information.
     *
     * @param jaxbObject The JAXB object to marshal
     * @return XML string representation
     * @throws JAXBException if marshalling fails
     */
    private static String marshalToString(SendMessageToCareType jaxbObject) {
        try {
            Marshaller marshaller = JAXB_CONTEXT.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);  // No XML declaration for body
            marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");

            StringWriter writer = new StringWriter();
            
            // Wrap object in JAXBElement using ObjectFactory
            // This is necessary because SendMessageToCareType lacks @XmlRootElement annotation
            ObjectFactory factory = new ObjectFactory();
            JAXBElement<SendMessageToCareType> jaxbElement = factory.createSendMessageToCare(jaxbObject);
            
            marshaller.marshal(jaxbElement, writer);
            return writer.toString();
        } catch (JAXBException e) {
            throw new RuntimeException("Failed to marshal SendMessageToCareType to XML", e);
        }
    }

    /**
     * Convert LocalDateTime to XMLGregorianCalendar.
     * Ensures proper format: YYYY-MM-DDThh:mm:ss
     */
    private static XMLGregorianCalendar localDateTimeToXmlGregorianCalendar(LocalDateTime localDateTime) {
        try {
            GregorianCalendar gregorianCalendar = GregorianCalendar.from(
                    localDateTime.atZone(ZoneId.systemDefault())
            );
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(gregorianCalendar);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert LocalDateTime to XMLGregorianCalendar", e);
        }
    }

    /**
     * Convert LocalDate to XMLGregorianCalendar.
     * Ensures proper format: YYYY-MM-DD
     */
    private static XMLGregorianCalendar localDateToXmlGregorianCalendar(LocalDate localDate) {
        try {
            GregorianCalendar gregorianCalendar = GregorianCalendar.from(
                    localDate.atStartOfDay(ZoneId.systemDefault())
            );
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(gregorianCalendar);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert LocalDate to XMLGregorianCalendar", e);
        }
    }
}


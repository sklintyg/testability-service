package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto;

/**
 * Swedish person ID structure: OID root + 12-digit personal number
 * Example:
 * root: "1.2.752.129.2.1.3.1 or 1.2.752.129.2.1.3.3" (Swedish citizen)
 * extension: "194011306125" (YYMMDDHHMMSS format)
 */
public record PersonIdDto(
        String root,
        String extension
) {

    public static final String FIXED_CODE_SYSTEM = "1.2.752.129.2.1.3.1";

    public PersonIdDto(String extension) {
        this(FIXED_CODE_SYSTEM, extension);
    }
}
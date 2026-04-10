package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto;

/**
 * Subject/Topic code for message classification.
 * Fixed codeSystem: "ffa59d8f-8d7e-46ae-ac9e-31804e8e8499"
 * <p>
 * Common codes:
 * - AVSTMN: Inquiry/Question (Avvikelsemelding)
 * - PAMIN: Reminder (Påminnelse)
 * - KOMPLT: Completion/Supplementary request (Komplettering)
 * - SVARFRAGEREFERENS: Answer to inquiry (Svar på fråga)
 * - KONTKT: Contact message
 * - OVRIGT: Other
 */
public record AmnesKodDto(
        String code,
        String codeSystem,
        String displayName
) {
    public static final String FIXED_CODE_SYSTEM = "ffa59d8f-8d7e-46ae-ac9e-31804e8e8499";

    public AmnesKodDto(String code, String displayName) {
        this(code, FIXED_CODE_SYSTEM, displayName);
    }
}


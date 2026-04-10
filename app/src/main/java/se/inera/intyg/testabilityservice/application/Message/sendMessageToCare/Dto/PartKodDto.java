package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto;

/**
 * Party/Organization code for sender classification.
 * Fixed codeSystem: "769bb12b-bd9f-4203-a5cd-fd14f2eb3b80"
 * <p>
 * Common codes:
 * - FKASSA: Försäkringskassan (Swedish Social Insurance Agency)
 * - FKORT: Försäkringskassan (Alternative code)
 * - ARBETSFORMEDLINGEN: Employment Agency
 * - etc.
 */
public record PartKodDto(
        String code,
        String codeSystem,
        String displayName
) {
    public static final String FIXED_CODE = "FKASSA";
    public static final String FIXED_CODE_SYSTEM = "769bb12b-bd9f-4203-a5cd-fd14f2eb3b80";
    public static final String FIXED_DISPLAY_NAME = "Försäkringskassan";

    public PartKodDto() {
        this(FIXED_CODE, FIXED_CODE_SYSTEM, FIXED_DISPLAY_NAME);
    }
}


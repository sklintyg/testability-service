package se.inera.intyg.testabilityservice.application.certificate.soap.Dto;

/**
 * Reference to a previous message (used in replies and reminders).
 * Contains the message ID and optional reference ID.
 */
public record MeddelandeReferensDto(
        String meddelandeId,
        String referensId
) {
    public MeddelandeReferensDto(String meddelandeId) {
        this(meddelandeId, null);
    }
}


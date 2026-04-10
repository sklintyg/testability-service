package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto;

import java.util.List;

/**
 * Sender information for a message.
 * Includes the sending party (part) and optional contact information.
 */
public record SkickatAvDto(
        PartKodDto part,
        List<String> kontaktInfo
) {
    public SkickatAvDto(PartKodDto part) {
        this(part, List.of());
    }
}


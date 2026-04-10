package se.inera.intyg.testabilityservice.application.Message.sendMessageToCare.Dto;

/**
 * Request for completion of a specific question.
 * Used in KOMPLT (Completion) type messages.
 * Can appear multiple times in a single message.
 * <p>
 * Example:
 * fraggId: "6.2"
 * instans: null or 1
 * text: "Please provide more information about work environment"
 */
public record KompletteringDto(
        String frageId,         // Question ID (e.g., "8.1", "6.2")
        Integer instans,        // Instance number if question repeats (optional)
        String text             // What information/clarification is requested
) {
}


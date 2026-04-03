package se.inera.intyg.testabilityservice.application.certificate.soap.Dto;

/**
 * Certificate ID structure: OID (root) + ID extension
 * Example:
 * root: "TSTNMT2321000156-105F"
 * extension: "12345"
 */
public record IntygIdDto(
        String root,
        String extension
) {
}


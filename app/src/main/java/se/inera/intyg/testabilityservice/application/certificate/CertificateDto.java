package se.inera.intyg.testabilityservice.application.certificate;

import java.time.LocalDate;

public record CertificateDto(
        String certificateId,
        String patientName,
        String personNumber,
        String unitName,
        String certificateType,
        String certificateTypeVersion,
        String createdBy,
        LocalDate dateSigned
) {
}

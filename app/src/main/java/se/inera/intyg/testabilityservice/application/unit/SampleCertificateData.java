package se.inera.intyg.testabilityservice.application.unit;

import se.inera.intyg.testabilityservice.application.certificate.CertificateDto;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class SampleCertificateData {
    // Dictionary mapping HSA-id -> list of certificates for that unit.
    private static final Map<String, List<CertificateDto>> CERTIFICATES_BY_UNIT = Map.of(
            "TSTNMT2321000156-ALMC", List.of(
                    new CertificateDto("1", "Kalle Anka", "199304032395", "Alfa Medicincentrum", "Sjukintyg", "1.0", "Dr. House", LocalDate.of(2025, 1, 10)),
                    new CertificateDto("2", "Musse Pigg", "190010139814", "Alfa Medicincentrum", "Läkarintyg", "2.0", "Dr. Quinn", LocalDate.of(2025, 3, 22)),
                    new CertificateDto("3", "Långben", "202108312386", "Alfa Medicincentrum", "Sjukintyg", "1.0", "Dr. House", LocalDate.of(2025, 6, 5))
            ),
            "TSTNMT2321000156-10AM", List.of(
                    new CertificateDto("4", "Mimmi Pigg", "199512092397", "Alfa Allergimottagningen", "Allergityg", "1.1", "Dr. Doolittle", LocalDate.of(2025, 2, 14)),
                    new CertificateDto("5", "Pluto", "199211062394", "Alfa Allergimottagningen", "Sjukintyg", "1.0", "Dr. Quinn", LocalDate.of(2025, 4, 30))
            ),
            "TSTNMT2321000156-ALHM", List.of(
                    new CertificateDto("6", "Pelle Plutt", "201309082392", "Alfa Hudmottagningen", "Hudintyg", "1.0", "Dr. Derm", LocalDate.of(2025, 5, 18)),
                    new CertificateDto("7", "Joakim von Anka", "197808022391", "Alfa Hudmottagningen", "Sjukintyg", "1.0", "Dr. House", LocalDate.of(2025, 7, 2)),
                    new CertificateDto("8", "Björnligan", "199601038905", "Alfa Hudmottagningen", "Hudintyg", "2.0", "Dr. Derm", LocalDate.of(2025, 9, 9))
            ),
            "TSTNMT2321000156-ALIM", List.of(
                    new CertificateDto("9", "Knatte Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("10", "Fnatte Anka", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("11", "Kajsa Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("12", "Besil Basil", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("13", "Mikael Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("14", "Rosa Anka", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("15", "Viktor Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("16", "Beata Berg", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("17", "Ludvig Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("18", "Britta Backe", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("19", "Roberta Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("20", "Berit Blomberg", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("21", "Randolph Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("22", "Barbro Bengtsson", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("23", "Sören Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("24", "Berta Blomqvist", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("25", "Sture Anka", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("26", "Betty Bä", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27)),
                    new CertificateDto("27", "Tjögo Tjugo", "199701242381", "Alfa Infektionsmottagningen", "Infektionsintyg", "1.0", "Dr. House", LocalDate.of(2025, 8, 11)),
                    new CertificateDto("28", "Birgitta Berg", "198811162380", "Alfa Infektionsmottagningen", "Sjukintyg", "1.0", "Dr. Doolittle", LocalDate.of(2025, 10, 27))
            )
    );

    // Returns the list of certificates for the given HSA-id, or an empty list if not found.
    public static List<CertificateDto> getCertificatesByHsaId(String hsaId) {
        return CERTIFICATES_BY_UNIT.getOrDefault(hsaId, Collections.emptyList());
    }
}

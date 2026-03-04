package se.inera.intyg.testabilityservice.application.unit;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.inera.intyg.testabilityservice.application.certificate.CertificateDto;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/v1/unit")
public class UnitController {

    //Returnerar Lista på alla enheter med tillhörande HSA-id.
    @GetMapping("")
    public List<UnitDto> getUnits() {
        return List.of(
                new UnitDto("TSTNMT2321000156-ALMC", "Alfa Medicincentrum"),
                new UnitDto("TSTNMT2321000156-10AM", "Alfa Allergimottagningen"),
                new UnitDto("TSTNMT2321000156-ALHM", "Alfa Hudmottagningen"),
                new UnitDto("TSTNMT2321000156-ALIM", "Alfa Infektionsmottagningen")
        );
    }

    //Returnerar alla intyg utifrån en specificerad enhet.
    @GetMapping("/{id}/certificates")
    public List<CertificateDto> getCertificates(@PathVariable String id) {
        return List.of(
                new CertificateDto(
                        "1",
                        "Kalle Anka",
                        "19500101-1234",
                        "Alfa Medicincentrum",
                        "Sjukintyg",
                        "1.0",
                        "Dr. House",
                        LocalDate.now()));
    }
}
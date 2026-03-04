package se.inera.intyg.testabilityservice.application.certificate;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

//Returnerar alla intyg utifrån en specificerad enhet
@RestController
@RequestMapping("/v1/certificate")
public class CertificateController {

    @GetMapping("/{id}/messages")
    public List<CertificateMessageDto> getCertificateMessages(@PathVariable String id) {
        return List.of(
                    new CertificateMessageDto(
                        "1",
                        "Gata23g3a",
                        "None",
                        "Komplettering",
                        "Själva kompletteringsmeddelandet",
                        "FK",
                        LocalDate.now(),
                        LocalDate.now(),
                        LocalDate.now(),
                        LocalDate.now(),
                        "1",
                        "2",
                        LocalDate.now(),
                        "None",
                        "2"
                    )
        );
    }

    @GetMapping("/{id}/config")
    public List<CertificateConfig> getCertificateConfig(@PathVariable String id) {
        //Returneras modellen för ett intyg
        //typ av meddelande, enum av typer (avstämning, kontakt påminselse etc).
        //fråge id tillsammans med textobjekt

        return List.of(
                CertificateConfig.AVSTAMNING,
                CertificateConfig.CONTACT,
                CertificateConfig.REMINDER,
                CertificateConfig.OTHER,
                CertificateConfig.KOMPLETTERING
        );
    }
}

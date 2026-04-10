package se.inera.intyg.testabilityservice.application.certificate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//Returnerar alla intyg utifrån en specificerad enhet
@RestController
@RequestMapping("/v1/certificate")
public class CertificateController {

    @GetMapping("/{id}/messages")
    public List<CertificateMessageDto> getCertificateMessages(@PathVariable String id) {
        return SampleMessageData.getMessagesByCertificateId(id);
    }

    @GetMapping("/{certificateType}/v{certificateVersion}/fields")
    public List<Integer> getDataFields(@PathVariable String certificateType, @PathVariable String certificateVersion) {
        return CertificateDataFields.getDataFields(certificateType, certificateVersion);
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

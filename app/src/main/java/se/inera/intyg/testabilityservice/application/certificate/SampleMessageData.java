package se.inera.intyg.testabilityservice.application.certificate;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class SampleMessageData {

	private static final Map<String, List<CertificateMessageDto>> MESSAGES_BY_CERTIFICATE_ID = Map.of(
			"1", List.of(
					new CertificateMessageDto("m-1", "msg-1001", "None", "Komplettering", "Vanstra kna, behov av tillagg.", "FK", LocalDate.of(2026, 1, 10), LocalDate.of(2026, 1, 11), LocalDate.of(2026, 1, 11), LocalDate.of(2026, 1, 11), "1", "2", LocalDate.of(2026, 1, 25), "None", "1")
			),
			"2", List.of(
					new CertificateMessageDto("m-2", "msg-1002", "msg-1001", "Svar", "Komplettering skickad in.", "Vardenhet", LocalDate.of(2026, 1, 12), LocalDate.of(2026, 1, 12), LocalDate.of(2026, 1, 12), LocalDate.of(2026, 1, 12), "2", "1", LocalDate.of(2026, 1, 27), "staff-42", "2")
			),
			"3", List.of(
					new CertificateMessageDto("m-3", "msg-1003", "None", "Paminnelse", "Svar saknas pa tidigare fraga.", "FK", LocalDate.of(2026, 2, 3), LocalDate.of(2026, 2, 3), LocalDate.of(2026, 2, 3), LocalDate.of(2026, 2, 3), "3", "2", LocalDate.of(2026, 2, 14), "None", "3"),
					new CertificateMessageDto("m-4", "msg-1004", "msg-1003", "Svar", "Svar inlamnat av lakare.", "Vardenhet", LocalDate.of(2026, 2, 4), LocalDate.of(2026, 2, 4), LocalDate.of(2026, 2, 4), LocalDate.of(2026, 2, 4), "2", "1", LocalDate.of(2026, 2, 15), "staff-77", "3")
			),
			"4", List.of(
					new CertificateMessageDto("m-5", "msg-1005", "None", "Kontakt", "Kontakt med handlaggare etablerad.", "FK", LocalDate.of(2026, 2, 15), LocalDate.of(2026, 2, 15), LocalDate.of(2026, 2, 15), LocalDate.of(2026, 2, 15), "4", "1", LocalDate.of(2026, 2, 28), "None", "4")
			),
			"5", List.of(
					new CertificateMessageDto("m-6", "msg-1006", "None", "Ovrigt", "Administrativ anteckning.", "Vardenhet", LocalDate.of(2026, 2, 20), LocalDate.of(2026, 2, 20), LocalDate.of(2026, 2, 20), LocalDate.of(2026, 2, 20), "5", "1", LocalDate.of(2026, 3, 5), "staff-88", "5")
			),
			"6", List.of(
					new CertificateMessageDto("m-7", "msg-1007", "None", "Komplettering", "Behover tydligare funktionsnedsattning.", "FK", LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 1), "1", "2", LocalDate.of(2026, 3, 14), "None", "6")
			),
			"7", List.of(
					new CertificateMessageDto("m-8", "msg-1008", "None", "Paminnelse", "Svarstid passerad.", "FK", LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 10), "3", "2", LocalDate.of(2026, 3, 20), "None", "7")
			),
			"8", List.of(
					new CertificateMessageDto("m-9", "msg-1009", "msg-1008", "Svar", "Komplettering uppladdad.", "Vardenhet", LocalDate.of(2026, 3, 11), LocalDate.of(2026, 3, 11), LocalDate.of(2026, 3, 11), LocalDate.of(2026, 3, 11), "2", "1", LocalDate.of(2026, 3, 25), "staff-19", "8")
			),
			"9", List.of(
					new CertificateMessageDto("m-10", "msg-1010", "None", "Kontakt", "Telefonkontakt med patient etablerad.", "Vardenhet", LocalDate.of(2026, 3, 18), LocalDate.of(2026, 3, 18), LocalDate.of(2026, 3, 18), LocalDate.of(2026, 3, 18), "4", "1", LocalDate.of(2026, 3, 30), "staff-51", "9")
			),
			"10", List.of(
					new CertificateMessageDto("m-11", "msg-1011", "None", "Ovrigt", "Intyget avslutat och arkiverat.", "System", LocalDate.of(2026, 3, 21), LocalDate.of(2026, 3, 21), LocalDate.of(2026, 3, 21), LocalDate.of(2026, 3, 21), "5", "1", LocalDate.of(2026, 4, 1), "system", "10")
			)
	);

	public static List<CertificateMessageDto> getMessagesByCertificateId(String certificateId) {
		return MESSAGES_BY_CERTIFICATE_ID.getOrDefault(certificateId, Collections.emptyList());
	}
}

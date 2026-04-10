package se.inera.intyg.testabilityservice.application.certificate;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class CertificateDataFields {

    private static final Map<String, List<Integer>> DATA_FIELDS_BY_TYPE_AND_VERSION = Map.of(
            key("Sjukintyg", "1.0"), List.of(2, 6, 9, 12, 14, 17, 19, 21, 24, 28, 30),
            key("Lakarintyg", "2.0"), List.of(1, 3, 5, 8, 11, 13, 15, 18, 20, 22, 25, 27),
            key("Allergityg", "1.1"), List.of(4, 7, 10, 12, 16, 19, 20, 23, 24, 26, 29),
            key("Hudintyg", "1.0"), List.of(2, 5, 7, 9, 11, 14, 16, 18, 21, 23, 25, 28, 30),
            key("Hudintyg", "2.0"), List.of(1, 4, 6, 8, 10, 13, 15, 17, 20, 22, 24, 27, 29, 30),
            key("Infektionsintyg", "1.0"), List.of(3, 5, 8, 10, 12, 15, 18, 19, 22, 24, 26, 28)
    );

    public static List<Integer> getDataFields(String certificateType, String certificateVersion) {
        return DATA_FIELDS_BY_TYPE_AND_VERSION.getOrDefault(
                key(certificateType, certificateVersion),
                Collections.emptyList()
        );
    }

    private static String key(String certificateType, String certificateVersion) {
        String normalizedType = certificateType
                .toLowerCase(Locale.ROOT)
                .replace("ä", "a")
                .replace("å", "a")
                .replace("ö", "o");
        return normalizedType + "|" + certificateVersion;
    }
}

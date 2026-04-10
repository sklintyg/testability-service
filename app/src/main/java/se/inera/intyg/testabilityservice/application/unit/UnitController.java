package se.inera.intyg.testabilityservice.application.unit;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import se.inera.intyg.testabilityservice.application.certificate.CertificateDto;

import java.util.List;


@RestController
@RequestMapping("/v1/unit")
public class UnitController {
    
    private static final int DEFAULT_PAGE = 1;
    private static final int DEFAULT_PAGE_SIZE = 10;
    private static final int MAX_PAGE_SIZE = 100;
    private static final int[] ALLOWED_PAGE_SIZES = {10, 25, 50, 100};
    
    //Returnerar Lista på alla enheter med tillhörande HSA-id.
    @GetMapping("")
    public List<UnitDto> getUnits() {
        return SampleUnitData.getUnits();
    }

    /**
     * Returnerar alla intyg utifrån en specificerad enhet med pagination.
     *
     * @param id       HSA-id för enheten
     * @param page     Page number (1-based, default 1)
     * @param pageSize Items per page (default 10, max 100)
     * @return Paginated response with certificates and metadata
     */
    @GetMapping("/{id}/certificates")
    public PaginatedResponse<CertificateDto> getCertificates(
            @PathVariable String id,
            @RequestParam(defaultValue = "" + DEFAULT_PAGE) int page,
            @RequestParam(defaultValue = "" + DEFAULT_PAGE_SIZE) int pageSize) {
        
        // Validate page number
        if (page < 1) {
            throw new IllegalArgumentException("Page must be >= 1, got: " + page);
        }
        
        // Validate and cap page size
        if (pageSize <= 0) {
            throw new IllegalArgumentException("PageSize must be > 0, got: " + pageSize);
        }
        if (pageSize > MAX_PAGE_SIZE) {
            pageSize = MAX_PAGE_SIZE;
        }
        
        // Get all certificates for this unit
        List<CertificateDto> allCertificates = SampleCertificateData.getCertificatesByHsaId(id);
        long total = allCertificates.size();
        
        // Calculate pagination boundaries
        int startIndex = (page - 1) * pageSize;
        int endIndex = Math.min(startIndex + pageSize, (int) total);
        
        // Check if page is out of range
        if (startIndex >= total && total > 0) {
            throw new IllegalArgumentException(
                    "Page " + page + " out of range. Total pages: " + 
                    ((total + pageSize - 1) / pageSize));
        }
        
        // Extract page slice
        List<CertificateDto> pageData = allCertificates.subList(startIndex, endIndex);
        
        return new PaginatedResponse<>(pageData, total, page, pageSize);
    }
}
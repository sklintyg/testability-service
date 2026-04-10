package se.inera.intyg.testabilityservice.application.unit;

import java.util.List;

/**
 * Generic paginated response wrapper.
 * <p>
 * Provides pagination metadata along with the data.
 *
 * @param <T> The type of items in the paginated response
 */
public class PaginatedResponse<T> {

    private final List<T> data;
    private final long total;
    private final int page;
    private final int pageSize;
    private final long totalPages;

    public PaginatedResponse(List<T> data, long total, int page, int pageSize) {
        this.data = data;
        this.total = total;
        this.page = page;
        this.pageSize = pageSize;
        this.totalPages = (total + pageSize - 1) / pageSize;  // Ceiling division
    }

    public List<T> getData() {
        return data;
    }

    public long getTotal() {
        return total;
    }

    public int getPage() {
        return page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public long getTotalPages() {
        return totalPages;
    }
}


package tz.tekora.api.catalog;

import java.util.List;
import java.util.UUID;

/**
 * Simple paginated response for cursor-based pagination.
 * The client uses the 'nextCursor' value as the 'cursor' parameter in the next request.
 */
public class PaginatedResponse<T> {
    private final List<T> content;
    private final boolean hasNext;
    private final String nextCursor;

    public PaginatedResponse(List<T> content, boolean hasNext, String nextCursor) {
        this.content = content;
        this.hasNext = hasNext;
        this.nextCursor = nextCursor;
    }

    public List<T> getContent() {
        return content;
    }

    public boolean isHasNext() {
        return hasNext;
    }

    public String getNextCursor() {
        return nextCursor;
    }
}

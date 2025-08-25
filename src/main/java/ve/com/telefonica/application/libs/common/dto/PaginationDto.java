package ve.com.telefonica.application.libs.common.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class PaginationDto<T> {

    List<T> data;
    long total = 0;
    int page = 1;
    int limit = 10;
    boolean hasNext = false;
    boolean hasPrev = false;
    int next = 1;
    int prev = 1;
    int pages = 1;
    int last = 1;
    int first = 1;

    public PaginationDto() {
        this.data = new ArrayList<>();
    }

    public PaginationDto(List<T> data,
                         long total,
                         int page,
                         int limit) {

        this.data = data;
        this.limit = limit;
        this.page = page;
        this.total = total;

        createPagination();

    }

    void createPagination() {
        if (page == 1) {
            hasPrev = false;
            prev = 1;
        }

        if (page > 1) {
            hasPrev = true;
            prev = page - 1;
        }

        if (page * limit >= total) {
            hasNext = false;
            next = page;
        }
        if (page * limit < total) {
            hasNext = true;
            next = page + 1;
        }

        pages = (int) Math.ceil(total / (double) limit);
        last = pages;
    }
}
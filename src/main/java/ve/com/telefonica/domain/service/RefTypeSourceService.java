package ve.com.telefonica.domain.service;

import io.smallrye.mutiny.Uni;
import ve.com.telefonica.application.dto.request.SearchRefTypeSourceDto;
import ve.com.telefonica.application.libs.common.domain.RefTypeSource;
import ve.com.telefonica.application.libs.common.dto.PaginationDto;
import ve.com.telefonica.application.libs.common.dto.SearchDateRange;
import ve.com.telefonica.application.libs.common.dto.SearchGeneralParameters;

import java.util.List;

public interface RefTypeSourceService {
    Uni<RefTypeSource> get(Long id);

    Uni<RefTypeSource> create(RefTypeSource RefTypeSource);

    Uni<RefTypeSource> update(Long id, RefTypeSource RefTypeSource);

    Uni<Integer> remove(Long id);

    Uni<PaginationDto<RefTypeSource>> search(SearchGeneralParameters parameters, SearchRefTypeSourceDto searchRefSource);

    Uni<byte[]> generateExcel(SearchDateRange searchDateRange);

    Uni<List<RefTypeSource>> getAllById(List<Long> listId);

//    Uni<Long> count(SearchGeneralParameters parameters, SearchRefTypeSourceDto searchRefSource);
}

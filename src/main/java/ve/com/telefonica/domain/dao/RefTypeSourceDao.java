package ve.com.telefonica.domain.dao;

import io.smallrye.mutiny.Uni;
import ve.com.telefonica.application.dto.request.SearchRefTypeSourceDto;
import ve.com.telefonica.application.libs.common.domain.RefTypeSource;
import ve.com.telefonica.application.libs.common.dto.SearchDateRange;
import ve.com.telefonica.application.libs.common.dto.SearchGeneralParameters;

import java.util.List;

public interface RefTypeSourceDao {

    Uni<RefTypeSource> get(Long id);

    Uni<RefTypeSource> createOrUpdate(RefTypeSource RefTypeSource);

    Uni<Void> delete(Long id);

//    Uni<Long> count(SearchGeneralParameters parameters, SearchRefTypeSource searchRefTypeSource);

    Uni<List<RefTypeSource>> search(SearchGeneralParameters parameters, SearchRefTypeSourceDto searchRefTypeSource);

    Uni<List<RefTypeSource>> getAllById(List<Long> idList);

    Uni<Long> count(SearchGeneralParameters parameters, SearchRefTypeSourceDto searchRefTypeSource);

    Uni<List<RefTypeSource>> searchDateRange(SearchDateRange searchDateRange);
}

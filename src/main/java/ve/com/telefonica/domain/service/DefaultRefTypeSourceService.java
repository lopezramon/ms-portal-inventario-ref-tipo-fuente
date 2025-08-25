package ve.com.telefonica.domain.service;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jboss.logging.Logger;
import ve.com.telefonica.application.dto.request.SearchRefTypeSourceDto;
import ve.com.telefonica.application.libs.common.domain.RefTypeSource;
import ve.com.telefonica.application.libs.common.dto.PaginationDto;
import ve.com.telefonica.application.libs.common.dto.SearchDateRange;
import ve.com.telefonica.application.libs.common.dto.SearchGeneralParameters;
import ve.com.telefonica.domain.dao.RefTypeSourceDao;
import ve.com.telefonica.infrastructure.mapper.RefTypeSourceInfrastructureMapper;

import java.io.IOException;
import java.util.List;

import static ve.com.telefonica.application.libs.common.export.ExportUtil.*;

@ApplicationScoped
public class DefaultRefTypeSourceService implements RefTypeSourceService {

    private static final Logger LOG = Logger.getLogger(DefaultRefTypeSourceService.class);

    @Inject
    RefTypeSourceDao dao;

    @Inject
    RefTypeSourceInfrastructureMapper mapper;

    @Override
    public Uni<RefTypeSource> get(Long id) {
        return dao.get(id);
    }

    @Override
    public Uni<RefTypeSource> create(RefTypeSource refTypeSource) {
        return dao.createOrUpdate(refTypeSource);
    }

    @Override
    public Uni<RefTypeSource> update(Long id, RefTypeSource refTypeSource) {
        RefTypeSource ref = RefTypeSource
                .builder()
                .id(id)
                .label(refTypeSource.getLabel())
                .name(refTypeSource.getName())
                .status(refTypeSource.getStatus())
                .updatedBy(refTypeSource.getUpdatedBy())
                .build();
        return dao.createOrUpdate(ref);
    }

    @Override
    public Uni<Integer> remove(Long id) {
        return dao.delete(id).replaceWith(1);
    }

    @Override
    public Uni<PaginationDto<RefTypeSource>> search(SearchGeneralParameters parameters, SearchRefTypeSourceDto searchRefSource) {

        Uni<List<RefTypeSource>> data = dao.search(parameters, searchRefSource);
        Uni<Long> count = dao.count(parameters, searchRefSource);

        return Uni.combine().all().unis(data, count)
                .asTuple()
                .map(tuple -> {
                    List<RefTypeSource> resultList = tuple.getItem1();
                    Long totalCount = tuple.getItem2();

                    int currentPage = parameters.getPage();
                    int limit = parameters.getLimit();

                    return new PaginationDto<>(resultList, totalCount, currentPage, limit);
                })
                .onFailure().invoke(e -> LOG.error(e.getMessage(), e));
    }

    @Override
    public Uni<List<RefTypeSource>> getAllById(List<Long> listId) {
        return dao.getAllById(listId);
    }

    @Override
    public Uni<byte[]> generateExcel(SearchDateRange searchDateRange) {
        return dao.searchDateRange(searchDateRange)
                .onItem().transformToUni(refTypeSourceList ->
                        Uni.createFrom().item(() -> generateExcel(refTypeSourceList))
                );
    }

    private byte[] generateExcel(List<RefTypeSource> refTypeSourceList) {
        try {
            var workbook = new XSSFWorkbook();
            var titles = List.of("#", "Nombre de tipo fuente", "Etiqueta", "Estatus", "Creador", "Actualizador");
            var sheet = buildSheet(workbook, titles);
            int colNum;
            var rowNum = 1;
            for (var refTypeSource : refTypeSourceList) {
                colNum = 0;
                Row row = sheet.createRow(rowNum++);
                buildCell(null, row, colNum++, refTypeSource.getId());
                buildCell(null, row, colNum++, refTypeSource.getName());
                buildCell(null, row, colNum++, refTypeSource.getLabel());
                buildCell(null, row, colNum++, refTypeSource.getStatus());
                buildCell(null, row, colNum++, refTypeSource.getCreatedBy());
                buildCell(null, row, colNum, refTypeSource.getUpdatedBy());
            }
            return getBytesFromWorkbook(workbook);
        } catch (IOException iOException) {
            throw new RuntimeException("Problem generating excel file", iOException);
        }
    }



}

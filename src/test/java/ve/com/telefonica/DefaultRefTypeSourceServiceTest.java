package ve.com.telefonica;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ve.com.telefonica.application.dto.request.SearchRefTypeSourceDto;
import ve.com.telefonica.application.libs.common.domain.RefTypeSource;
import ve.com.telefonica.application.libs.common.dto.SearchGeneralParameters;
import ve.com.telefonica.domain.dao.RefTypeSourceDao;
import ve.com.telefonica.domain.service.RefTypeSourceService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@QuarkusTest
public class DefaultRefTypeSourceServiceTest {

    @InjectMock
    RefTypeSourceDao dao;

    @Inject
    RefTypeSourceService service;

    private static final Long ID = 1l;

    RefTypeSource refTypeSource = RefTypeSource.builder()
            .id(1L)
            .label("test")
            .name("test")
            .status(1)
            .build();

    SearchGeneralParameters generalParams = SearchGeneralParameters.builder()
            .page(1)
            .limit(10)
            .query("test")
            .orderBy("label")
            .build();

    SearchRefTypeSourceDto searchDto = SearchRefTypeSourceDto.builder()
            .label("testLabel")
            .name("testName")
            .build();

    @Test
    void create() {
        Mockito.when(dao.createOrUpdate(Mockito.any(RefTypeSource.class))).thenReturn(Uni.createFrom().item(refTypeSource));
        var result = service.create(refTypeSource).await().indefinitely();
        assertEquals(refTypeSource, result);
    }

    @Test
    void update() {
        Mockito.when(dao.createOrUpdate(Mockito.any(RefTypeSource.class))).thenReturn(Uni.createFrom().item(refTypeSource));
        var result = service.update(ID, refTypeSource).await().indefinitely();
        assertEquals(refTypeSource, result);
    }

    @Test
    void remove() {
        Mockito.when(dao.delete(Mockito.anyLong()))
                .thenReturn(Uni.createFrom().voidItem());
        var result = service.remove(ID).await().indefinitely();
        assertEquals(1, result);
    }


    @Test
    void search() {
        Mockito.when(dao.search(Mockito.any(), Mockito.any()))
                .thenReturn(Uni.createFrom().item(List.of(refTypeSource)));
        Mockito.when(dao.count(Mockito.any(), Mockito.any()))
                .thenReturn(Uni.createFrom().item(1L));

        var result = service.search(generalParams, searchDto).await().indefinitely();
        assertEquals(1, result.getData().size());
        assertEquals(refTypeSource, result.getData().get(0));
        assertEquals(1L, result.getTotal());
    }

    @Test
    void getById() {
        Mockito.when(dao.get(Mockito.eq(ID)))
                .thenReturn(Uni.createFrom().item(refTypeSource));
        var result = service.get(ID).await().indefinitely();
        assertEquals(refTypeSource, result);
    }

    @Test
    void getAllById() {
        List<Long> ids = List.of(1L, 2L);

        RefTypeSource refTypeSource2 = RefTypeSource.builder()
                .id(2L)
                .label("test2")
                .name("test2")
                .status(1)
                .build();

        List<RefTypeSource> expectedList = List.of(refTypeSource, refTypeSource2);

        Mockito.when(dao.getAllById(Mockito.eq(ids)))
                .thenReturn(Uni.createFrom().item(expectedList));

        var result = service.getAllById(ids).await().indefinitely();

        assertEquals(2, result.size());
        assertEquals(refTypeSource, result.get(0));
        assertEquals(refTypeSource2, result.get(1));
    }


}

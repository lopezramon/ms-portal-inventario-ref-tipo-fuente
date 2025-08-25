package ve.com.telefonica.application.resources;

import io.smallrye.faulttolerance.api.RateLimit;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.faulttolerance.Timeout;
import ve.com.telefonica.application.dto.request.SearchDateRangeRefTypeSourceRequestDto;
import ve.com.telefonica.application.mapper.RefTypeSourceAppMapper;
import ve.com.telefonica.domain.service.RefTypeSourceService;

import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Path("/api/v1/export")
@RateLimit(value = 2, window = 10)
@Produces(MediaType.APPLICATION_OCTET_STREAM)
public class RefTypeSourceExportRestController {
    @Inject
    RefTypeSourceService service;

    @Inject
    RefTypeSourceAppMapper mapper;

    private ExecutorService executor = Executors.newFixedThreadPool(10);

    /**
     * Generates an Excel file based on the provided search date range request.
     *
     * @param request the search date range request data transfer object
     * @return a Uni<Response> containing the generated Excel file
     */
    @Timeout(10000)
    @POST
    public Uni<Response> generateExcel(@Valid SearchDateRangeRefTypeSourceRequestDto request) {
        return Uni
                .createFrom()
                .item(request)
                .emitOn(executor)
                .onItem().transformToUni(params -> service.generateExcel(mapper.toDomain(params)))
                .onItem().transform(bytes -> Response.ok(bytes).type("application/x-xls").header("Content-Disposition", "attachment; filename=\"exportData_".concat(String.valueOf((new Date()).getTime())).concat(".xlsx\"")).build());
    }
}

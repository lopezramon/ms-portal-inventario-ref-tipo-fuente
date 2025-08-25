package ve.com.telefonica.application.resources;

import io.quarkus.grpc.GrpcService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import org.jboss.logging.Logger;
import ve.com.telefonica.application.mapper.RefTypeSourceAppMapper;
import ve.com.telefonica.application.validators.RefTypeSourceAppValidator;
import ve.com.telefonica.domain.service.RefTypeSourceService;
import ve.com.telefonica.grpc.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@GrpcService
public class RefTypeSourceController implements RefTypeSourceGrpcService {

    private static final Logger LOG = Logger.getLogger(RefTypeSourceController.class);

    @Inject
    RefTypeSourceService service;

    @Inject
    RefTypeSourceAppMapper mapper;

    @Inject
    RefTypeSourceAppValidator validator;

    private ExecutorService executor = Executors.newFixedThreadPool(10);

    @Transactional
    @Override
    public Uni<RefTypeSourceReply> create(CreateRefTypeSourceRequest request) {
        return Uni
                .createFrom()
                .item(mapper.toDomain(request))
                .map(item -> validator.validate(item))
                .emitOn(executor)
                .onItem().transformToUni(item -> {
                    LOG.debugf("RefTypeSourceController.create %s", item);
                    return service
                            .create(item)
                            .map(o -> mapper.toResponse(o));
                });
    }

    @Transactional
    @Override
    public Uni<RefTypeSourceReply> update(UpdateRefTypeSourceRequest request) {
        return Uni
                .createFrom()
                .item(mapper.toDomain(request))
                .map(item -> validator.validateWithId(item))
                .emitOn(executor)
                .onItem().transformToUni(item -> {
                    LOG.debugf("RefTypeSourceController.update %s", item);
                    return service
                            .update(item.getId(), item)
                            .map(o -> mapper.toResponse(o));
                });
    }

    @Override
    public Uni<RefTypeSourceReply> get(GetRefTypeSourceRequest request) {
        return Uni
                .createFrom()
                .item(request.getId())
                .emitOn(executor)
                .onItem().transformToUni(id -> {
                    LOG.debugf("RefTypeSourceController.get %d", id);
                    return service
                            .get(id.longValue())
                            .map(item -> mapper.toResponse(item));
                });
    }

    @Override
    public Uni<GetAllRefTypeSourceReply> getAll(GetAllRefTypeSourceRequest request) {
        return Uni
                .createFrom()
                .item(request.getIdList())
                .emitOn(executor)
                .onItem().transformToUni(idList -> {
                    LOG.debugf("RefTypeSourceController.getAll %d", idList.toString());
                    return service
                            .getAllById(idList.stream().map(id -> (long) id).toList())
                            .map(item -> mapper.toResponse(item));
                });
    }

    @Override
    public Uni<EmptyRefTypeSourceReply> remove(GetRefTypeSourceRequest request) {
        return Uni
                .createFrom()
                .item(request.getId())
                .emitOn(executor)
                .onItem().transformToUni(id -> {
                    LOG.debugf("RefTypeSourceController.remove %d", id);
                    return service
                            .remove(id.longValue())
                            .map(item -> EmptyRefTypeSourceReply.getDefaultInstance());
                });
    }

    @Override
    public Uni<SearchRefTypeSourceReply> search(SearchRefTypeSourceRequest request) {
        return Uni
                .createFrom()
                .item(mapper.toDomain(request))
                .emitOn(executor)
                .onItem().transformToUni(item -> {
                    LOG.debugf("RefTypeSourceController.search %s", item);
                    return service
                            .search(item, mapper.toSearchRefTypeSource(request))
                            .map(page -> mapper.toResponse(page));
                });
    }
}

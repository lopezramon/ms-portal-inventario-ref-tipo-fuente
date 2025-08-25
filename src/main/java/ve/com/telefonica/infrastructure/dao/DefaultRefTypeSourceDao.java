package ve.com.telefonica.infrastructure.dao;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.reactive.mutiny.Mutiny;
import org.jboss.logging.Logger;
import ve.com.telefonica.application.dto.request.SearchRefTypeSourceDto;
import ve.com.telefonica.application.libs.common.domain.RefTypeSource;
import ve.com.telefonica.application.libs.common.dto.SearchDateRange;
import ve.com.telefonica.application.libs.common.dto.SearchGeneralParameters;
import ve.com.telefonica.application.libs.common.exceptions.RefSourceNotFoundException;
import ve.com.telefonica.application.libs.common.exceptions.RefTypeSourceNotFoundException;
import ve.com.telefonica.domain.dao.RefTypeSourceDao;
import ve.com.telefonica.infrastructure.mapper.RefTypeSourceInfrastructureMapper;
import ve.com.telefonica.infrastructure.model.RefTypeSourceEntity;

import java.util.*;

@ApplicationScoped
@Slf4j
public class DefaultRefTypeSourceDao implements RefTypeSourceDao {

    private static final Logger LOG = Logger.getLogger(DefaultRefTypeSourceDao.class);

    @Inject
    Mutiny.SessionFactory sessionFactory;

    @Inject
    RefTypeSourceInfrastructureMapper mapper;

    @Override
    public Uni<RefTypeSource> get(Long id) {
        return sessionFactory.withSession(session -> session.find(RefTypeSourceEntity.class, id))
                .onFailure().invoke(e -> LOG.error(e.getMessage(), e))
                .onItem().ifNull().failWith(RefTypeSourceNotFoundException::new)
                .map(mapper::toDomain)
                .onFailure().recoverWithUni(e -> {
                    LOG.error("Failed to get RefTypeSource with id " + id, e);
                    return Uni.createFrom().failure(e);
                });
    }

    @Override
    public Uni<RefTypeSource> createOrUpdate(RefTypeSource refTypeSource) {
        LOG.info(refTypeSource.toString());
        return sessionFactory.withTransaction(session -> {
            Uni<RefTypeSourceEntity> entityUni;
            if (Optional.ofNullable(refTypeSource.getId()).isPresent()) {
                entityUni = session.find(RefTypeSourceEntity.class, refTypeSource.getId())
                        .onFailure().invoke(e -> LOG.error(e.getMessage(), e))
                        .onItem().ifNull().failWith(RefSourceNotFoundException::new)
                        .invoke(entity -> mapper.toEntity(entity, refTypeSource));
            } else {
                entityUni = Uni.createFrom().item(mapper.toEntity(refTypeSource));
            }
            return entityUni
                    .flatMap(entity -> session.persist(entity).replaceWith(entity))
                    .onFailure().invoke(e -> LOG.error(e.getMessage(), e))
                    .map(entity -> mapper.toDomain(entity));
        });
    }

    @Override
    public Uni<Void> delete(Long id) {
        LOG.debugf("DefaultTypeRefSourceDao.delete - Se eliminara el registro con id %d", id);
        return sessionFactory.withTransaction(session ->
                        session.find(RefTypeSourceEntity.class, id)
                                .onFailure().invoke(e -> LOG.error(e.getMessage(), e))
                                .onItem().ifNull().failWith(RefSourceNotFoundException::new)
                                .flatMap(session::remove))
                .onItemOrFailure().transformToUni((unused, failure) -> {
                    if (failure != null) {
                        return Uni.createFrom().failure(failure);
                    } else {
                        LOG.debugf("DefaultTypeRefSourceDao.delete - Registro con id %d eliminado", id);
                        return Uni.createFrom().voidItem();
                    }
                });
    }

    @Override
    public Uni<List<RefTypeSource>> search(SearchGeneralParameters parameters, SearchRefTypeSourceDto searchRefTypeSource) {
        String query = parameters.getQuery() != null ? parameters.getQuery().toLowerCase() : "";
        StringBuilder queryFilter = new StringBuilder(" FROM RefTypeSourceEntity r WHERE (LOWER(r.label) LIKE :q OR LOWER(r.name) LIKE :q) ");
        Map<String, Object> params = new HashMap<>();
        params.put("q", "%" + query + "%");

        if (searchRefTypeSource.getLabel() != null && !searchRefTypeSource.getLabel().isEmpty()) {
            queryFilter.append(" AND LOWER(r.label) LIKE :label ");
            params.put("label", "%" + searchRefTypeSource.getLabel().toLowerCase() + "%");
        }
        if (searchRefTypeSource.getName() != null && !searchRefTypeSource.getName().isEmpty()) {
            queryFilter.append(" AND LOWER(r.name) LIKE :name ");
            params.put("name", "%" + searchRefTypeSource.getName().toLowerCase() + "%");
        }

        if (searchRefTypeSource.getStatus() != null && !searchRefTypeSource.getStatus().isEmpty()) {
            queryFilter.append(" AND r.status = :status");
            params.put("status", searchRefTypeSource.getStatus());
        }

        int page = Math.max(parameters.getPage(), 1);
        int limit = parameters.getLimit();
        int startAt = (page - 1) * limit;

        LOG.debugf("DefaultRefTypeSourceDao.search %s", queryFilter);
        String finalQuery = queryFilter.toString();
        return sessionFactory.withSession(session -> {
            var muQuery = session.createQuery(finalQuery, RefTypeSourceEntity.class);
            params.forEach(muQuery::setParameter);
            return muQuery
                    .setFirstResult(startAt)
                    .setMaxResults(limit)
                    .getResultList()
                    .map(list -> {
                        LOG.info(list);
                        return list.stream()
                                .map(mapper::toDomain)
                                .toList();
                    });
        }).onFailure().invoke(e -> LOG.error(e.getMessage(), e));
    }


    @Override
    public Uni<List<RefTypeSource>> getAllById(List<Long> idList) {
        if (idList == null || idList.isEmpty()) {
            return Uni.createFrom().item(Collections.emptyList());
        }

        String query = "FROM RefTypeSourceEntity r WHERE r.id IN :idList";
        Map<String, Object> params = new HashMap<>();
        params.put("idList", idList);

        return sessionFactory.withSession(session -> {
                    var muQuery = session.createQuery(query, RefTypeSourceEntity.class);
                    muQuery.setParameter("idList", idList);

                    return muQuery.getResultList()
                            .map(list -> {
                                LOG.info("Retrieved entities: " + list);
                                return list.stream()
                                        .map(mapper::toDomain)
                                        .toList();
                            });
                })
                .onFailure().invoke(e -> LOG.error("Error retrieving RefTypeSource by IDs: {}", e.getMessage(), e));
    }


    @Override
    public Uni<Long> count(SearchGeneralParameters parameters, SearchRefTypeSourceDto searchRefTypeSource) {
        String baseQuery = "SELECT COUNT(r) FROM RefTypeSourceEntity r";
        List<String> conditions = new ArrayList<>();
        Map<String, Object> params = new HashMap<>();

        if (searchRefTypeSource.getLabel() != null && !searchRefTypeSource.getLabel().isEmpty()) {
            conditions.add("LOWER(r.label) LIKE :label");
            params.put("label", "%" + searchRefTypeSource.getLabel().toLowerCase() + "%");
        }
        if (searchRefTypeSource.getName() != null && !searchRefTypeSource.getName().isEmpty()) {
            conditions.add("LOWER(r.name) LIKE :name");
            params.put("name", "%" + searchRefTypeSource.getName().toLowerCase() + "%");
        }

        String queryFilter = baseQuery;
        if (!conditions.isEmpty()) {
            queryFilter += " WHERE " + String.join(" AND ", conditions);
        }
        String finalQuery = queryFilter;
        return sessionFactory.withSession(session -> {
            var muQuery = session.createQuery(finalQuery, Long.class);
            params.forEach(muQuery::setParameter);

            return muQuery.getSingleResult()
                    .onItem().invoke(count -> LOG.info("Count result: " + count))
                    .onFailure().invoke(e -> LOG.error("Error counting RefTypeSource: {}", e.getMessage(), e));
        }).onFailure().invoke(e -> LOG.error(e.getMessage(), e));
    }


    @Override
    public Uni<List<RefTypeSource>> searchDateRange(SearchDateRange searchDateRange) {
        return sessionFactory.withSession(session -> session.createQuery("from RefTypeSourceEntity r where r.createdAt between :startDate and :endDate", RefTypeSourceEntity.class)
                .setParameter("startDate", searchDateRange.getCreatedStartDate())
                .setParameter("endDate", searchDateRange.getCreatedEndDate())
                .getResultList()
                .onItem().transform(refTypeSourceEntities -> mapper.toDomains(refTypeSourceEntities))
                .onFailure().invoke(e -> LOG.error(e.getMessage(), e))
        );
    }

}

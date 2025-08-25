package ve.com.telefonica.infrastructure.mapper;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import ve.com.telefonica.application.libs.common.domain.RefTypeSource;
import ve.com.telefonica.application.libs.common.utils.MapperDto;
import ve.com.telefonica.infrastructure.model.RefTypeSourceEntity;

import java.util.List;

@Singleton
public class RefTypeSourceInfrastructureMapper {

    @Inject
    MapperDto mapper;

    public List<RefTypeSource> toDomains(List<RefTypeSourceEntity> refTypeSourceEntities) {
        return refTypeSourceEntities.stream().map(this::toDomain).toList();
    }

    public RefTypeSource toDomain(RefTypeSourceEntity entity) {
        return mapper.create(entity, RefTypeSource.class);
    }

    public RefTypeSourceEntity toEntity(RefTypeSource strategy) {
        return mapper.create(strategy, RefTypeSourceEntity.class);
    }

    public void toEntity(RefTypeSourceEntity entity, RefTypeSource refTypeSource) {
        entity.setLabel(refTypeSource.getLabel());
        entity.setName(refTypeSource.getName());
        entity.setStatus(refTypeSource.getStatus());
        if(refTypeSource.getCreatedBy()!=null && !refTypeSource.getCreatedBy().isEmpty()) {
            entity.setCreatedBy(refTypeSource.getCreatedBy());
        }
        entity.setUpdatedBy(refTypeSource.getUpdatedBy());
    }

}

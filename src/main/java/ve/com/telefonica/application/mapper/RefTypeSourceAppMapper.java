package ve.com.telefonica.application.mapper;

import com.google.protobuf.Timestamp;
import jakarta.inject.Singleton;
import ve.com.telefonica.application.dto.request.SearchDateRangeRefTypeSourceRequestDto;
import ve.com.telefonica.application.dto.request.SearchRefTypeSourceDto;
import ve.com.telefonica.application.libs.common.domain.RefTypeSource;
import ve.com.telefonica.application.libs.common.dto.PaginationDto;
import ve.com.telefonica.application.libs.common.dto.SearchDateRange;
import ve.com.telefonica.application.libs.common.dto.SearchGeneralParameters;
import ve.com.telefonica.grpc.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Singleton
public class RefTypeSourceAppMapper {

    public RefTypeSource toDomain(CreateRefTypeSourceRequest request) {
        return RefTypeSource
                .builder()
                .label(request.getLabel())
                .name(request.getName())
                .status(request.getStatus())
                .createdBy(request.getUserId())
                .updatedBy(request.getUserId())
                .build();
    }

    public RefTypeSource toDomain(UpdateRefTypeSourceRequest request) {
        return RefTypeSource
                .builder()
                .id((long) request.getId())
                .label(request.getLabel())
                .name(request.getName())
                .status(request.getStatus())
                .updatedBy(request.getUserId())
                .build();
    }

    public GetAllRefTypeSourceReply toResponse(List<RefTypeSource> refTypeSourceList) {
        return GetAllRefTypeSourceReply
                .newBuilder()
                .addAllData(refTypeSourceList
                        .stream()
                        .map(this::toResponse)
                        .toList())
                .build();
    }
//    public RefTypeSource toDomain(CreateRefTypeSourceRequestDto dto) {
//        return RefTypeSource.builder()
//                .label(dto.getLabel())
//                .name(dto.getName())
//                .status(dto.getStatus())
//                .createdBy("Angel lugo")
//                .build();
//    }

    public SearchDateRange toDomain(SearchDateRangeRefTypeSourceRequestDto dto) {
        return SearchDateRange.builder()
                .createdStartDate(dto.getCreatedStartDate())
                .createdEndDate(dto.getCreatedEndDate())
                .build();
    }

    public SearchRefTypeSourceDto toSearchRefTypeSource(SearchRefTypeSourceRequest request) {
        SearchRefTypeSourceDto.SearchRefTypeSourceDtoBuilder search = SearchRefTypeSourceDto
                .builder();
                if(request.getLabel() != null && !request.getLabel().isEmpty()) {
                    search.label(request.getLabel());
                }
                if(request.getName() != null && !request.getName().isEmpty()) {
                    search.name(request.getName());
                }
                if(request.getStatus() != null && !request.getStatus().isEmpty()) {
                    search.status(request.getStatus());
                }
                return search.build();
    }

    public SearchGeneralParameters toDomain(SearchRefTypeSourceRequest request) {
        return SearchGeneralParameters
                .builder()
                .limit(request.getResultsPerPage())
                .page(request.getPageNumber())
                .query(request.getQuery())
                .build();
    }

    public SearchRefTypeSourceReply toResponse(PaginationDto<RefTypeSource> dto) {
        return SearchRefTypeSourceReply
                .newBuilder()
                .setLimit(dto.getLimit())
                .setPage(dto.getPage())
                .setTotal((int) dto.getTotal())
                .setPages(dto.getPages())
                .addAllData(dto
                        .getData()
                        .stream()
                        .map(this::toResponse)
                        .toList()
                )
                .build();
    }

    public RefTypeSourceReply toResponse(RefTypeSource o) {
        RefTypeSourceReply.Builder builder = RefTypeSourceReply
                .newBuilder()
                .setId(o.getId().intValue())
                .setLabel(o.getLabel())
                .setName(o.getName())
                .setStatus(o.getStatus());
        var createdAt = localDateTimeToGrpcTimestamp(o.getCreatedAt());
        if (createdAt != null) {
            builder.setCreatedAt(createdAt);
        }
        var updatedAt = localDateTimeToGrpcTimestamp(o.getUpdatedAt());
        if (updatedAt != null) {
            builder.setUpdatedAt(updatedAt);
        }
        if (o.getCreatedBy() != null) {
            builder.setCreatedBy(o.getCreatedBy());
        }
        if (o.getUpdatedBy() != null) {
            builder.setUpdatedBy(o.getUpdatedBy());
        }
        return builder.build();
    }


    public static Timestamp localDateTimeToGrpcTimestamp(LocalDateTime localDateTime) {
        if (localDateTime == null) return null;
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        return Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }
}

package ve.com.telefonica.application.config;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import org.modelmapper.AbstractConverter;
import org.modelmapper.Converter;
import ve.com.telefonica.application.libs.common.utils.MapperDto;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.UUID;

public class App {

    @Produces
    @ApplicationScoped
    Gson produceGsonService() {
        ExclusionStrategy strategy = new ExclusionStrategy() {
            @Override
            public boolean shouldSkipField(FieldAttributes field) {
                if (field.getName().equals("memoizedSize")
                        || field.getName().equals("memoizedHashCode")
                        || field.getName().equals("memoizedIsInitialized")
                        || field.getName().equals("unknownFields")
                ) {
                    return true;
                }
                return false;
            }

            @Override
            public boolean shouldSkipClass(Class<?> clazz) {
                return false;
            }
        };

        return new GsonBuilder()
                .addSerializationExclusionStrategy(strategy)
                .create();
    }

    @Produces
    @ApplicationScoped
    MapperDto produceModelMapper() {
        MapperDto mapper = MapperDto.getInstance();
        addConvertTypes(mapper);
        return mapper;
    }

    private void addConvertTypes(MapperDto cdto) {

        Converter<Instant, LocalDate> instantToLocalDate = new AbstractConverter<Instant, LocalDate>() {
            protected LocalDate convert(Instant source) {
                return source == null ? null : source.atZone(ZoneId.of("UTC")).toLocalDate();
            }
        };

        Converter<Instant, LocalDateTime> instantToLocalDateTime = new AbstractConverter<Instant, LocalDateTime>() {
            protected LocalDateTime convert(Instant source) {
                return source == null ? null : source.atZone(ZoneId.of("UTC")).toLocalDateTime();
            }
        };

        cdto.getMapper().addConverter(instantToLocalDate);
        cdto.getMapper().addConverter(instantToLocalDateTime);

        Converter<UUID, String> uuidToString = new AbstractConverter<UUID, String>() {
            protected String convert(UUID source) {
                return source == null ? null : source.toString();
            }
        };

        Converter<String, UUID> strToUUID = new AbstractConverter<String, UUID>() {
            protected UUID convert(String source) {
                return source == null ? null : UUID.fromString(source);
            }
        };

        cdto.getMapper().addConverter(uuidToString);
        cdto.getMapper().addConverter(strToUUID);
    }
}

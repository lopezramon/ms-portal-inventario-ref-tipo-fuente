package ve.com.telefonica.application.libs.common.utils;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class MapperDto {

    private ModelMapper modelMapper;
    private MapperDto(){
        modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STANDARD);
    }
    private static class Impl {
        private static final MapperDto INSTANCE = new MapperDto();
    }
    public static MapperDto getInstance() {
        return Impl.INSTANCE;
    }
    public <T,V> List get(List<T> dtos, Class<V> p)
    {
        if (null==dtos) return Collections.emptyList();

        return dtos
                .stream()
                .map(item->{
                    return create(item,p);
                })
                .collect(Collectors.toList());
    }
    public <T> T create(Object o, Class<T> p){
        if (null==o) return null;
        return (T) getInstance().modelMapper.map(o, p);
    }

    public ModelMapper getMapper() {
        return getInstance().modelMapper;
    }
}
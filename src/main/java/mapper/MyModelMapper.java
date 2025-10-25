package mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MyModelMapper {

    private final ModelMapper modelMapper;

    @Autowired
    public MyModelMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public <O, D> D convertValue(O origin, Class<D> destination) {
        return modelMapper.map(origin, destination);
    }

    public <O, D> List<D> convertList(List<O> origins, Class<D> destination) {
        List<D> destinations = new ArrayList<>();

        origins.stream().map(origin -> convertValue(origin, destination)).forEach(destinations::add);

        return destinations;
    }
}

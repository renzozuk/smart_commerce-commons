package mapper.config;

import model.dto.*;
import model.entities.*;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        modelMapper.createTypeMap(Consumer.class, ConsumerDTO.class)
                .addMapping(Consumer::getId, ConsumerDTO::setId)
                .addMapping(Consumer::getName, ConsumerDTO::setName);

        modelMapper.createTypeMap(ConsumerDTO.class, Consumer.class)
                .addMapping(ConsumerDTO::getId, Consumer::setId)
                .addMapping(ConsumerDTO::getName, Consumer::setName);

        modelMapper.createTypeMap(Product.class, ProductDTO.class)
                .addMapping(Product::getId, ProductDTO::setId)
                .addMapping(Product::getName, ProductDTO::setName)
                .addMapping(Product::getDescription, ProductDTO::setDescription)
                .addMapping(Product::getPrice, ProductDTO::setPrice);

        modelMapper.createTypeMap(ProductDTO.class, Product.class)
                .addMapping(ProductDTO::getId, Product::setId)
                .addMapping(ProductDTO::getName, Product::setName)
                .addMapping(ProductDTO::getDescription, Product::setDescription)
                .addMapping(ProductDTO::getPrice, Product::setPrice);

        modelMapper.createTypeMap(ProductUnit.class, ProductUnitDTO.class)
                .addMapping(ProductUnit::getId, ProductUnitDTO::setId)
                .addMapping(ProductUnit::getStatus, ProductUnitDTO::setStatus);

        modelMapper.createTypeMap(ProductUnitDTO.class, ProductUnit.class)
                .addMapping(ProductUnitDTO::getId, ProductUnit::setId)
                .addMapping(ProductUnitDTO::getStatus, ProductUnit::setStatus);

        modelMapper.createTypeMap(Purchase.class, PurchaseResponse.class)
                .addMapping(Purchase::getId, PurchaseResponse::setId)
                .addMapping(Purchase::getConsumer, PurchaseResponse::setConsumer)
                .addMapping(Purchase::getUnits, PurchaseResponse::setUnits)
                .addMapping(Purchase::getInstant, PurchaseResponse::setInstant);

        modelMapper.createTypeMap(PurchasePostRequest.class, Purchase.class)
                .addMapping(PurchasePostRequest::getId, Purchase::setId);

        modelMapper.createTypeMap(PurchaseUpdateRequest.class, Purchase.class)
                .addMapping(PurchaseUpdateRequest::getId, Purchase::setId);

        modelMapper.createTypeMap(Return.class, ReturnResponse.class)
                .addMapping(Return::getId, ReturnResponse::setId)
                .addMapping(Return::getConsumerId, ReturnResponse::setConsumerId)
                .addMapping(Return::getUnits, ReturnResponse::setUnits)
                .addMapping(Return::getReason, ReturnResponse::setReason)
                .addMapping(Return::getInstant, ReturnResponse::setInstant);

        modelMapper.createTypeMap(ReturnPostRequest.class, Return.class)
                .addMapping(ReturnPostRequest::getId, Return::setId);

        modelMapper.createTypeMap(ReturnUpdateRequest.class, Return.class)
                .addMapping(ReturnUpdateRequest::getId, Return::setId);

        modelMapper.createTypeMap(View.class, ViewDTO.class)
                .addMapping(View::getId, ViewDTO::setId)
                .addMapping(View::getInstant, ViewDTO::setInstant);

        modelMapper.createTypeMap(ViewDTO.class, View.class)
                .addMapping(ViewDTO::getId, View::setId)
                .addMapping(ViewDTO::getInstant, View::setInstant);

        return modelMapper;
    }
}

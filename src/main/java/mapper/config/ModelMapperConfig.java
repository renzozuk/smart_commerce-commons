package mapper.config;

import model.dto.*;
import model.entities.*;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper modelMapper = new ModelMapper();

        modelMapper.createTypeMap(Consumer.class, ConsumerDTO.class)
                .addMapping(Consumer::getId, ConsumerDTO::setId);

        modelMapper.createTypeMap(ConsumerDTO.class, Consumer.class)
                .addMapping(ConsumerDTO::getId, Consumer::setId);

        modelMapper.createTypeMap(Product.class, ProductDTO.class)
                .addMapping(Product::getId, ProductDTO::setId);

        modelMapper.createTypeMap(ProductDTO.class, Product.class)
                .addMapping(ProductDTO::getId, Product::setId);

        modelMapper.createTypeMap(ProductUnit.class, ProductUnitDTO.class)
                .addMapping(ProductUnit::getId, ProductUnitDTO::setId);

        modelMapper.createTypeMap(ProductUnitDTO.class, ProductUnit.class)
                .addMapping(ProductUnitDTO::getId, ProductUnit::setId);

        modelMapper.createTypeMap(Purchase.class, PurchaseResponse.class)
                .addMapping(Purchase::getId, PurchaseResponse::setId);

        modelMapper.createTypeMap(PurchasePostRequest.class, Purchase.class)
                .addMapping(PurchasePostRequest::getId, Purchase::setId);

        modelMapper.createTypeMap(PurchaseUpdateRequest.class, Purchase.class)
                .addMapping(PurchaseUpdateRequest::getId, Purchase::setId);

        modelMapper.createTypeMap(Return.class, ReturnResponse.class)
                .addMapping(Return::getId, ReturnResponse::setId);

        modelMapper.createTypeMap(ReturnPostRequest.class, Return.class)
                .addMapping(ReturnPostRequest::getId, Return::setId);

        modelMapper.createTypeMap(ReturnUpdateRequest.class, Return.class)
                .addMapping(ReturnUpdateRequest::getId, Return::setId);

        modelMapper.createTypeMap(View.class, ViewDTO.class)
                .addMapping(View::getId, ViewDTO::setId);

        modelMapper.createTypeMap(ViewDTO.class, View.class)
                .addMapping(ViewDTO::getId, View::setId);

        return modelMapper;
    }
}

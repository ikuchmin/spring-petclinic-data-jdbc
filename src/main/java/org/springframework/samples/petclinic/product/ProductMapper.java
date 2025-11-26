package org.springframework.samples.petclinic.product;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {
    Product toEntity(ProductDto productDto);

    ProductDto toProductDto(Product product);

    Product updateWithNull(ProductDto productDto, @MappingTarget Product product);

    Product toEntity(org.springframework.samples.petclinic.order.OrderExtendedDto.OrderItemDto.ProductDto productDto);

    org.springframework.samples.petclinic.order.OrderExtendedDto.OrderItemDto.ProductDto toProductDto1(Product product);

    Product toEntity(org.springframework.samples.petclinic.order.OrderExtendedDto2.OrderItemDto.ProductDto productDto);

    org.springframework.samples.petclinic.order.OrderExtendedDto2.OrderItemDto.ProductDto toProductDto2(Product product);
}

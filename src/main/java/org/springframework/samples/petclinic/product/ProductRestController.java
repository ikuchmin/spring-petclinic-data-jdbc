package org.springframework.samples.petclinic.product;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/rest/products")
public class ProductRestController {

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    private final ObjectMapper objectMapper;

    public ProductRestController(ProductRepository productRepository,
                                 ProductMapper productMapper,
                                 ObjectMapper objectMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public PagedModel<ProductDto> getAll(Pageable pageable) {
        Page<Product> products = productRepository.findAll(pageable);
        Page<ProductDto> productDtoPage = products.map(productMapper::toProductDto);
        return new PagedModel<>(productDtoPage);
    }

    @GetMapping("/{id}")
    public ProductDto getOne(@PathVariable Long id) {
        Optional<Product> productOptional = productRepository.findById(id);
        return productMapper.toProductDto(productOptional.orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id))));
    }

    @GetMapping("/by-ids")
    public List<ProductDto> getMany(@RequestParam List<Long> ids) {
        List<Product> products = productRepository.findAllById(ids);
        return products.stream()
            .map(productMapper::toProductDto)
            .toList();
    }

    @PostMapping
    public ProductDto create(@RequestBody ProductDto dto) {
        Product product = productMapper.toEntity(dto);
        Product resultProduct = productRepository.save(product);
        return productMapper.toProductDto(resultProduct);
    }

    @PatchMapping("/{id}")
    public ProductDto patch(@PathVariable Long id, @RequestBody JsonNode patchNode) throws IOException {
        Product product = productRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id)));

        ProductDto productDto = productMapper.toProductDto(product);
        objectMapper.readerForUpdating(productDto).readValue(patchNode);
        productMapper.updateWithNull(productDto, product);

        Product resultProduct = productRepository.save(product);
        return productMapper.toProductDto(resultProduct);
    }

    @PatchMapping
    public List<Long> patchMany(@RequestParam List<Long> ids, @RequestBody JsonNode patchNode) throws IOException {
        Collection<Product> products = productRepository.findAllById(ids);

        for (Product product : products) {
            ProductDto productDto = productMapper.toProductDto(product);
            objectMapper.readerForUpdating(productDto).readValue(patchNode);
            productMapper.updateWithNull(productDto, product);
        }

        List<Product> resultProducts = productRepository.saveAll(products);
        return resultProducts.stream()
            .map(Product::getId)
            .toList();
    }

    @DeleteMapping("/{id}")
    public ProductDto delete(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            productRepository.delete(product);
        }
        return productMapper.toProductDto(product);
    }

    @DeleteMapping
    public void deleteMany(@RequestParam List<Long> ids) {
        productRepository.deleteAllById(ids);
    }
}

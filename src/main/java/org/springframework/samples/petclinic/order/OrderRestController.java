package org.springframework.samples.petclinic.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping("/rest/orders")
public class OrderRestController {

    private final OrderRepository orderRepository;

    private final OrderMapper orderMapper;

    private final OrderItemMapper orderItemMapper;

    private final OrderExtendedMapper orderExtendedMapper;

    public OrderRestController(OrderRepository orderRepository,
                               OrderMapper orderMapper,
                               OrderItemMapper orderItemMapper,
                               OrderExtendedMapper orderExtendedMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.orderItemMapper = orderItemMapper;
        this.orderExtendedMapper = orderExtendedMapper;
    }

    @PostMapping
    public OrderDto create(@RequestBody OrderCreateRequest orderCreateRequest) {
        Order order = orderMapper.toEntity(orderCreateRequest);
        Order resultOrder = orderRepository.save(order);
        return orderMapper.toOrderDto(resultOrder);
    }

    @GetMapping("/{id}")
    public OrderDto getOne(@PathVariable Long id) {
        Optional<Order> orderOptional = orderRepository.findById(id);
        return orderMapper.toOrderDto(orderOptional.orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id))));
    }

    @GetMapping
    public PagedModel<OrderDto> getAll(OrderFilter filter, Pageable pageable) {
        Page<Order> orders = orderRepository.findAllWithFiltering(filter.toCriteria(), pageable);
        Page<OrderDto> orderDtoPage = orders.map(orderMapper::toOrderDto);
        return new PagedModel<>(orderDtoPage);
    }

    @PostMapping("/{orderId}/items")
    public OrderDto addOrderItem(@RequestBody OrderItemCreateDto orderItemCreateDto,
                                 @PathVariable("orderId") Long orderId) {

        Order order = orderRepository.findById(orderId).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(orderId)));

        OrderItem orderItem = orderItemMapper.toEntity(orderItemCreateDto);

        order.getOrderItems().add(orderItem);

        Order savedOrder = orderRepository.save(order);

        return orderMapper.toOrderDto(savedOrder);
    }

    @GetMapping("/{id}/extended")
    public OrderExtendedDto getExtendedOne(@PathVariable Long id) {
        Optional<Order> orderOptional = orderRepository.findById(id);
        return orderExtendedMapper.toOrderExtendedDto(orderOptional.orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id))), new OrderExtendedMapper.OrderExtendedDtoLoadedContext(null));
    }
}


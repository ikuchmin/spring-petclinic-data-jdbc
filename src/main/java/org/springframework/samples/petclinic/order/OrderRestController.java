package org.springframework.samples.petclinic.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/orders")
public class OrderRestController {

    private final OrderRepository orderRepository;

    private final OrderMapper orderMapper;

    public OrderRestController(OrderRepository orderRepository,
                               OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }

    @GetMapping
    public PagedModel<OrderMinimalDto> getAll(Pageable pageable) {
        Page<Order> orders = orderRepository.findAll(pageable);
        Page<OrderMinimalDto> orderMinimalDtoPage = orders.map(orderMapper::toOrderMinimalDto);
        return new PagedModel<>(orderMinimalDtoPage);
    }
}


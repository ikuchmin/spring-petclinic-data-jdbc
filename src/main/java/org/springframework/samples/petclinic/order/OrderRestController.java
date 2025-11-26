package org.springframework.samples.petclinic.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.payment.Payment;
import org.springframework.samples.petclinic.payment.PaymentRepository;
import org.springframework.samples.petclinic.product.Product;
import org.springframework.samples.petclinic.product.ProductRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/rest/orders")
public class OrderRestController {

    private final OrderRepository orderRepository;

    private final OrderMapper orderMapper;

    private final OrderItemMapper orderItemMapper;

    private final OrderExtendedMapper orderExtendedMapper;
    private final OwnerRepository ownerRepository;
    private final ProductRepository productRepository;
    private final PaymentRepository paymentRepository;

    private final OrderExtended2Mapper orderExtended2Mapper;

    public OrderRestController(OrderRepository orderRepository,
                               OrderMapper orderMapper,
                               OrderItemMapper orderItemMapper,
                               OrderExtendedMapper orderExtendedMapper, OwnerRepository ownerRepository, ProductRepository productRepository, PaymentRepository paymentRepository,
                               OrderExtended2Mapper orderExtended2Mapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.orderItemMapper = orderItemMapper;
        this.orderExtendedMapper = orderExtendedMapper;
        this.ownerRepository = ownerRepository;
        this.productRepository = productRepository;
        this.paymentRepository = paymentRepository;
        this.orderExtended2Mapper = orderExtended2Mapper;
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

    @GetMapping("/{id}/extended")
    public OrderExtendedDto getExtendedOne(@PathVariable Long id) {
        Optional<Order> orderOptional = orderRepository.findById(id);
        Order order = orderOptional.orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id)));

        Owner owner = ownerRepository.findById(order.getOwner().getId());

        List<Long> productIds = order.getOrderItems().stream()
            .map(oi -> oi.getProduct().getId()).toList();

        List<Product> products = productRepository.findAllById(productIds);

        List<Long> paymentIds = order.getOrderPaymentRefs().stream()
            .map(ref -> ref.getPayment().getId()).toList();

        List<Payment> payments = paymentRepository.findAllById(paymentIds);

        return orderExtendedMapper.toOrderExtendedDto(order,
            new OrderExtendedMapper.OrderExtendedDtoLoadedContext(owner, products, payments));
    }

    @GetMapping("/{id}/extended2")
    public OrderExtendedDto2 getOne1(@PathVariable Long id) {
        Optional<Order> orderOptional = orderRepository.findById(id);
        Order order = orderOptional.orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id)));

        Owner owner = ownerRepository.findById(order.getOwner().getId());

        List<Long> productIds = order.getOrderItems().stream()
            .map(oi -> oi.getProduct().getId()).toList();

        List<Product> products = productRepository.findAllById(productIds);

        List<Long> paymentIds = order.getOrderPaymentRefs().stream()
            .map(ref -> ref.getPayment().getId()).toList();

        List<Payment> payments = paymentRepository.findAllById(paymentIds);

        return orderExtended2Mapper.toOrderExtendedDto2(order,
            new OrderExtended2Mapper.OrderExtendedDto2LoadedContext(products, payments));
    }

    @GetMapping
    public PagedModel<OrderDto> getAll(OrderFilter filter, Pageable pageable) {
        Page<Order> orders = orderRepository.findAllWithFiltering(filter.toCriteria(), pageable);
        Page<OrderDto> orderDtoPage = orders.map(orderMapper::toOrderDto);
        return new PagedModel<>(orderDtoPage);
    }

    @PostMapping("/{orderId}/items")
    public OrderDto addOrderItem(@RequestBody OrderItemCreateRequest orderItemCreateRequest,
                                 @PathVariable("orderId") Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(orderId)));

        OrderItem orderItem = orderItemMapper.toEntity(orderItemCreateRequest);

        order.getOrderItems().add(orderItem);

        return orderMapper.toOrderDto(orderRepository.save(order));
    }
}


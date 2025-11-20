package org.springframework.samples.petclinic.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.Pet;
import org.springframework.samples.petclinic.owner.PetRepository;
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

    private final OrderExtendedMapper orderExtendedMapper;
    private final OwnerRepository ownerRepository;
    private final PetRepository petRepository;
    private final ProductRepository productRepository;
    private final PaymentRepository paymentRepository;

    public OrderRestController(OrderRepository orderRepository,
                               OrderMapper orderMapper,
                               OrderExtendedMapper orderExtendedMapper, OwnerRepository ownerRepository, PetRepository petRepository, ProductRepository productRepository, PaymentRepository paymentRepository) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.orderExtendedMapper = orderExtendedMapper;
        this.ownerRepository = ownerRepository;
        this.petRepository = petRepository;
        this.productRepository = productRepository;
        this.paymentRepository = paymentRepository;
    }

    @GetMapping
    public PagedModel<OrderMinimalDto> getAll(Pageable pageable) {
        Page<Order> orders = orderRepository.findAll(pageable);
        Page<OrderMinimalDto> orderMinimalDtoPage = orders.map(orderMapper::toOrderMinimalDto);
        return new PagedModel<>(orderMinimalDtoPage);
    }

    @PostMapping
    public OrderDto create(@RequestBody OrderCreateRequestDto orderCreateRequestDto) {
        Order order = orderMapper.toEntity(orderCreateRequestDto);
        Order resultOrder = orderRepository.save(order);
        return orderMapper.toOrderDto(resultOrder);
    }

    @PostMapping("{orderId}/items")
    public OrderDto addOrderItem(@PathVariable("orderId") Long orderId,
                                 @RequestBody OrderCreateRequestDto.OrderItemDto orderItemRequestDto) {
        Order order = orderRepository.findById(orderId).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(orderId)));

        OrderItem orderItem = orderMapper.toEntity(orderItemRequestDto);
        order.getOrderItems().add(orderItem);

        Order updatedOrder = orderRepository.save(order);

        return orderMapper.toOrderDto(updatedOrder);
    }

    @GetMapping("/{id}")
    public OrderExtendedDto findById(@PathVariable Long id) {
        Order order = orderRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id)));

        Owner owner = ownerRepository.findById(order.getOwner().getId());
        Pet pet = petRepository.findById(order.getPet_id());
        List<Product> products = productRepository.findAllById(order.getOrderItems()
            .stream().map(oi -> oi.getProduct().getId()).toList());

        List<Payment> payments = paymentRepository.findAllById(order.getOrderPaymentRefs()
            .stream().map(pr -> pr.getPayment().getId()).toList());

        return orderExtendedMapper.toOrderExtendedDto(order,
            new OrderExtendedMapper.OrderExtendedDtoLoadedContext(owner, pet, products, payments));
    }
}


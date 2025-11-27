package org.springframework.samples.petclinic.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.ListCrudRepository;

import java.time.Instant;
import java.util.Collection;
import java.util.List;

public interface OrderRepository extends ListCrudRepository<Order, Long>, CriteriaOrderRepository {
    Page<Order> findAll(Pageable pageable);

    Page<Order> findByLastModifiedDateLessThanAndOrderStatusIn(Instant lastModifiedDate,
                                                               Collection<OrderStatus> orderStatuses,
                                                               Pageable pageRequest);
}

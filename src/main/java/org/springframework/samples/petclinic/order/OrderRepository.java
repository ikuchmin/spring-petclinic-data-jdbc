package org.springframework.samples.petclinic.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.ListCrudRepository;

import java.time.Instant;
import java.util.Collection;

public interface OrderRepository extends ListCrudRepository<Order, Long>, OrderCriteriaRepository {
    Page<Order> findAll(Pageable pageable);

    Page<Order> findAllByLastModifiedDateBeforeAndOrderStatusIn(Instant lastModifiedDate, Collection<OrderStatus> orderStatuses, Pageable pageable);
}

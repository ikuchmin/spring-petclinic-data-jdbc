package org.springframework.samples.petclinic.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.Repository;

public interface OrderRepository extends ListCrudRepository<Order, Long>, CriteriaOrderRepository {
    Page<Order> findAll(Pageable pageable);
}

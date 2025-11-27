package org.springframework.samples.petclinic.order;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.Repository;

import java.time.Instant;

public interface OrderScheduleRepository extends Repository<Order, Long> {

    @Modifying
    @Query("""
        UPDATE order_
           SET order_status = 'CANCELLED'
         WHERE last_modified_date < :expirationDate
           AND order_status IN ('NEW', 'PROCESSING')
        """)
    int cancelToOldUnPaidOrders(Instant expirationDate);
}

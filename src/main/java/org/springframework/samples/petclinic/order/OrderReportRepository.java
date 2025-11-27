package org.springframework.samples.petclinic.order;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.Repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public interface OrderReportRepository extends Repository<Order, Long> {


    @Query("""
            SELECT o.id, o.number, o.owner_id, o.owner_pet_id,
                   o.owner_visit_id, o.order_status, o.total_amount,
                   o.created_date, o.last_modified_date,
                   sum(oi.quantity * p.price) as total_amount_actual
            FROM order_ o
            JOIN order_item oi ON (oi.order__id = o.id)
            JOIN product p ON (oi.product_id = p.id)
            WHERE o.order_status NOT IN ('NEW', 'PROCESSING') AND o.total_amount >= :minTotalAmount
              AND o.created_date BETWEEN :createdDateStart AND :createdDateEnd
            GROUP BY o.id, o.number, o.owner_id, o.owner_pet_id,
                     o.owner_visit_id, o.order_status, o.total_amount,
                     o.created_date, o.last_modified_date
        """)
    List<OrderChangingTotalAmountReportDto> loadDataForChangingTotalAmountReport(BigDecimal minTotalAmount,
                                                                                 Instant createdDateStart, Instant createdDateEnd);
}

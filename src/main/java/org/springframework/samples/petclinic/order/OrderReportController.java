package org.springframework.samples.petclinic.order;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Set;

@RestController
@RequestMapping("/rest/reports")
public class OrderReportController {

    private final OrderReportRepository orderReportRepository;

    public OrderReportController(OrderReportRepository orderReportRepository) {
        this.orderReportRepository = orderReportRepository;
    }

    @GetMapping("/amountChanging")
    public Set<OrderChangingAmountReportDto> findDataForChangingAmountReport(@RequestParam BigDecimal minTotalAmount, @RequestParam Instant createdDateStart, @RequestParam Instant createdDateEnd) {
        return orderReportRepository.findDataForChangingAmountReport(minTotalAmount, createdDateStart, createdDateEnd);
    }
}


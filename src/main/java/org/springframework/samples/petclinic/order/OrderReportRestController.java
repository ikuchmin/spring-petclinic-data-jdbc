package org.springframework.samples.petclinic.order;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/rest/orders")
public class OrderReportRestController {

    private final OrderReportRepository orderReportRepository;

    public OrderReportRestController(OrderReportRepository orderReportRepository) {
        this.orderReportRepository = orderReportRepository;
    }

    @GetMapping("/changing-amont-report")
    public List<OrderChangingTotalAmountReportDto> loadDataForChangingAmountReport(@RequestParam BigDecimal minTotalAmount, @RequestParam Instant createdDateStart, @RequestParam Instant createdDateEnd) {
        return orderReportRepository.loadDataForChangingAmountReport(minTotalAmount, createdDateStart, createdDateEnd);
    }
}


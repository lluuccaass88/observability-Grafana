package orders.observability.controller;

import io.micrometer.core.instrument.MeterRegistry;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import orders.observability.dto.OrderDTO;
import orders.observability.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController("order")
@RequiredArgsConstructor
public class OrderController {

  private final OrderService orderService;

  private final MeterRegistry meterRegistry;

  @PostMapping
  @ResponseStatus(code = HttpStatus.CREATED)
  @Operation(summary = "New Order", description = "Register a new order.")
  public OrderDTO registerCommission(@Valid @RequestBody OrderDTO orderDTO) throws IOException {
    meterRegistry.counter("order_requests_total", "method", "GET").increment();
    return orderService.saveOrder(orderDTO);
  }

  @GetMapping
  @Operation(summary = "Consult a order", description = "Get details of the order.")
  public OrderDTO findOrderById() throws IOException, InterruptedException {
    meterRegistry.counter("order_requests_total", "method", "POST").increment();
    return orderService.getOrders();
  }

}
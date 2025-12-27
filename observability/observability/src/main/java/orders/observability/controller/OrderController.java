package orders.observability.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import orders.observability.dto.OrderDTO;
import orders.observability.service.OrderService;
import org.springframework.beans.factory.parsing.Problem;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController("/order")
@RequiredArgsConstructor
public class OrderController {

  private final OrderService orderService;

  @PostMapping
  @ResponseStatus(code = HttpStatus.CREATED)
  @Operation(summary = "Nova comissão", description = "Register a new order.", tags = {"orders"},
    responses = {
      @ApiResponse(responseCode = "201", description = "Criado", content =
        @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = OrderDTO.class))),
      @ApiResponse(responseCode = "400", description = "Requisição inválida", content =
        @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(implementation = Problem.class)))
      }
  )
  public OrderDTO registerCommission(@Valid @RequestBody OrderDTO orderDTO) throws IOException {
    return orderService.saveOrder(orderDTO);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Consult a order",
          description = "Get the details of the order corresponding to the ID.")
  public OrderDTO findOrderById(@PathVariable final Integer id) throws IOException {
    return orderService.findById(id);
  }


}

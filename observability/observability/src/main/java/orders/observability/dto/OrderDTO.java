package orders.observability.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import orders.observability.service.OrderStatus;

@Data
@NoArgsConstructor
public class OrderDTO {
  private Integer id;
  private OrderStatus status;
  private String description;
  private String customerName;
}

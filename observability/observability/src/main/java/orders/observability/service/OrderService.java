package orders.observability.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import orders.observability.dto.OrderDTO;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
@RequiredArgsConstructor
public class OrderService {

  private final FileService fileService;

  private static final String FILE_NAME = "orders.json";

  public OrderDTO saveOrder(OrderDTO orderDTO) throws IOException {
    try {
      fileService.writeFile(orderDTO, FILE_NAME);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }

    return orderDTO;
  }

  public OrderDTO findById(Integer id) throws IOException {

    Path path = Path.of(FILE_NAME);
    if (!Files.exists(path)) {
      throw new RuntimeException("Pedido não encontrado para o id: " + id);
    }
    String content = Files.readString(path);

    return new ObjectMapper().readValue(content, OrderDTO.class);


  }

}

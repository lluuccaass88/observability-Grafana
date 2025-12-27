package orders.observability.service;

import orders.observability.dto.OrderDTO;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class FileService {

  public void writeFile(OrderDTO orderDTO, String location) throws IOException {
    ObjectMapper mapper = new ObjectMapper();
    String content = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(orderDTO);

    Files.writeString(Path.of(location), content);
  }

  public static OrderDTO readFile(String location) throws IOException {
    String content = Files.readString(Path.of(location));
    ObjectMapper mapper = new ObjectMapper();
    return mapper.readValue(content, OrderDTO.class);
  }

}

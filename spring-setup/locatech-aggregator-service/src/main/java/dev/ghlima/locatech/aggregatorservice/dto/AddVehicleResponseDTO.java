package dev.ghlima.locatech.aggregatorservice.dto;

import org.springframework.graphql.data.method.annotation.SchemaMapping;

@SchemaMapping("AddVehicleResponse")
public class AddVehicleResponseDTO {
  private Long vehicleId;
  private Long message;

  public AddVehicleResponseDTO(Long vehicleId, Long message) {
    this.vehicleId = vehicleId;
    this.message = message;
  }

  public Long getVehicleId() {
    return vehicleId;
  }

  public void setVehicleId(Long vehicleId) {
    this.vehicleId = vehicleId;
  }

  public Long getMessage() {
    return message;
  }

  public void setMessage(Long message) {
    this.message = message;
  }
}


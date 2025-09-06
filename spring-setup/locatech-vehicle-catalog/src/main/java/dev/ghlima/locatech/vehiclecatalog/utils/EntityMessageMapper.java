package dev.ghlima.locatech.vehiclecatalog.utils;

import dev.ghlima.locatech.vehiclecatalog.entity.Vehicle;
import dev.ghlima.locatech.catalog.AddVehicleRequest;
import dev.ghlima.locatech.catalog.GetVehicleByIdResponse;
import dev.ghlima.locatech.catalog.VehicleProto;
import dev.ghlima.locatech.catalog.ListAvailableVehiclesResponse;
import dev.ghlima.locatech.catalog.AddVehicleResponse;

import java.util.List;

public class EntityMessageMapper {
  public static Vehicle toEntity(AddVehicleRequest vehicleRequest) {
    return new Vehicle(
      vehicleRequest.getVehicle().getMake(),
      vehicleRequest.getVehicle().getModel(),
      vehicleRequest.getVehicle().getCategory(),
      vehicleRequest.getVehicle().getIsAvailable()
    );
  }

  public static GetVehicleByIdResponse toVehicleProtoMessage(Vehicle vehicle) {
    return GetVehicleByIdResponse.newBuilder().setVehicle(
      VehicleProto.newBuilder()
        .setId(vehicle.getId())
        .setMake(vehicle.getMake())
        .setModel(vehicle.getModel())
        .setCategory(vehicle.getCategory())
        .setIsAvailable(vehicle.isAvailable())
    ).build();
  }
  
  public static ListAvailableVehiclesResponse toListAvailableVehicleResponseMessage(
    List<Vehicle> vehicles
  ) {
    var vehiclesProto = vehicles.stream().map(vehicle ->
      VehicleProto.newBuilder()
        .setId(vehicle.getId())
        .setMake(vehicle.getMake())
        .setModel(vehicle.getModel())
        .setCategory(vehicle.getCategory())
        .setIsAvailable(vehicle.isAvailable())
        .build()
    ).toList();
    
    return ListAvailableVehiclesResponse.newBuilder()
      .addAllVehicles(vehiclesProto)
      .build();
  }
  
  public static AddVehicleResponse toAddVehicleResponseMessage(Vehicle vehicle) {
    return AddVehicleResponse.newBuilder()
      .setVehicleId(vehicle.getId())
      .setMessage("Vehicle added successfully")
      .build();
  }
}

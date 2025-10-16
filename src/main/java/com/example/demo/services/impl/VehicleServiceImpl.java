package com.example.demo.services.impl;

import com.example.demo.daos.VehicleDao;
import com.example.demo.dtos.VehicleDto;
import com.example.demo.models.Vehicle;
import com.example.demo.services.VehicleService;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@EnableJpaRepositories("com.example.demo.daos")
public class VehicleServiceImpl implements VehicleService {

    private final VehicleDao vehicleDao;

    public VehicleServiceImpl(VehicleDao vehicleDao) {
        this.vehicleDao = vehicleDao;
    }

    @Override
    public ResponseEntity<VehicleDto> addVehicle(VehicleDto vehicleDto) {

        try{
            Vehicle vehicle = new Vehicle();
            vehicle.setVehicleName(vehicleDto.getVehicleName());
            vehicle.setVehicleModel(vehicleDto.getVehicleModel());
            vehicle.setVehicleStatus(true);
            vehicleDao.save(vehicle);

            vehicleDto.setResponse("Success");

            return new ResponseEntity<>(vehicleDto, HttpStatus.CREATED);
        }
        catch (Exception e){
            vehicleDto.setResponse("Fail");
            return new ResponseEntity<>(vehicleDto, HttpStatus.CREATED);
//            e.printStackTrace();
        }

//        return null;
    }

    @Override
    public ResponseEntity<VehicleDto> updateVehicle(Long vehicleId, VehicleDto vehicleDto) {
        try{

            Optional<Vehicle> vehicle = vehicleDao.findById(vehicleId);
            if (vehicle.isPresent()){

                vehicle.get().setVehicleName(vehicleDto.getVehicleName());
                vehicle.get().setVehicleModel(vehicleDto.getVehicleModel());
                vehicleDao.save(vehicle.get());
                vehicleDto.setResponse("Success");

                return new ResponseEntity<>(vehicleDto, HttpStatus.CREATED);
            }else{
                vehicleDto.setResponse("Not updated");
                return new ResponseEntity<>(vehicleDto, HttpStatus.CREATED);
            }
        }
        catch (Exception e){
            vehicleDto.setResponse("Fail");
            return new ResponseEntity<>(vehicleDto, HttpStatus.CREATED);
        }
    }

    @Override
    public ResponseEntity<VehicleDto> deleteVehicle(Long vehicleId) {

        VehicleDto vehicleDto = new VehicleDto();

        try{

            Optional<Vehicle> vehicle = vehicleDao.findById(vehicleId);
            if (vehicle.isPresent()){

                vehicle.get().setVehicleStatus(false);
                vehicleDao.save(vehicle.get());

                vehicleDto.setResponse("Success");
                vehicleDto.setVehicleModel(vehicle.get().getVehicleModel());
                vehicleDto.setVehicleName(vehicle.get().getVehicleName());
                vehicleDto.setVehicleStatus(vehicle.get().isVehicleStatus());

                return new ResponseEntity<>(vehicleDto, HttpStatus.CREATED);
            }else{
                vehicleDto.setResponse("Not deleted");
                return new ResponseEntity<>(vehicleDto, HttpStatus.CREATED);
            }
        }
        catch (Exception e){
            vehicleDto.setResponse("Fail");
            return new ResponseEntity<>(vehicleDto, HttpStatus.CREATED);
        }
    }

    @Override
    public ResponseEntity<List<VehicleDto>> getAllVehicleDetails() {
        try{

            List<VehicleDto> newVehiDto = new ArrayList<>();

            List<Vehicle> vehicles = vehicleDao.findAllByVehicleStatus(true);
            if (!vehicles.isEmpty()){

                for(Vehicle vehicle: vehicles){
                    VehicleDto vehicleDto = new VehicleDto();

                    vehicleDto.setVehicleId(vehicle.getVehicleId());
                    vehicleDto.setVehicleName(vehicle.getVehicleName());
                    vehicleDto.setVehicleModel(vehicle.getVehicleModel());
                    vehicleDto.setVehicleStatus(vehicle.isVehicleStatus());
                    vehicleDto.setResponse("Success");

                    newVehiDto.add(vehicleDto);
                }

                return new ResponseEntity<>(newVehiDto, HttpStatus.CREATED);
            }else{
//                vehicleDto.setResponse("Not deleted");
                return new ResponseEntity<>(newVehiDto, HttpStatus.BAD_REQUEST);
            }
        }
        catch (Exception e){
//            vehicleDto.setResponse("Fail");
            List<VehicleDto> newVehiDto = new ArrayList<>();
            return new ResponseEntity<>(newVehiDto, HttpStatus.CREATED);
        }
    }

    @Override
    public ResponseEntity<List<VehicleDto>> getAllVehicleDetailsTable() {
        try{

            List<VehicleDto> newVehiDto = new ArrayList<>();

            List<Vehicle> vehicles = vehicleDao.findAllByVehicleStatus(true);
            if (!vehicles.isEmpty()){

                for(Vehicle vehicle: vehicles){
                    VehicleDto vehicleDto = new VehicleDto();

                    vehicleDto.setVehicleId(vehicle.getVehicleId());
                    vehicleDto.setVehicleName(vehicle.getVehicleName());
                    vehicleDto.setVehicleModel(vehicle.getVehicleModel());
                    vehicleDto.setVehicleStatus(vehicle.isVehicleStatus());
                    vehicleDto.setResponse("Success");

                    newVehiDto.add(vehicleDto);
                }

                return new ResponseEntity<>(newVehiDto, HttpStatus.CREATED);
            }else{
//                vehicleDto.setResponse("Not deleted");
                return new ResponseEntity<>(newVehiDto, HttpStatus.BAD_REQUEST);
            }
        }
        catch (Exception e){
//            vehicleDto.setResponse("Fail");
            List<VehicleDto> newVehiDto = new ArrayList<>();
            return new ResponseEntity<>(newVehiDto, HttpStatus.CREATED);
        }
    }


}

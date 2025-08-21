package com.geom.grandprix.controller;

import com.geom.grandprix.dto.DriverDto;
import com.geom.grandprix.service.DriverService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/drivers")
@AllArgsConstructor
public class DriverController {
    private DriverService driverService;

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDriver(@PathVariable("id") Long driverId){
        driverService.deleteDriver(driverId);
        return ResponseEntity.ok("Deleted");
    }

    @GetMapping
    public ResponseEntity<List<DriverDto>> getDrivers(){
        List<DriverDto> driverDto = driverService.getDrivers();
        return ResponseEntity.ok(driverDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DriverDto> getDriver(@PathVariable("id") Long driverId){
        DriverDto driverDto = driverService.getDriver(driverId);
        return ResponseEntity.ok(driverDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DriverDto> updateDriver(@PathVariable("id") Long driverId,
                                                  @RequestBody DriverDto driverDto){
        DriverDto updatedDriver = driverService.updateDriver(driverId,driverDto);
        return  ResponseEntity.ok(updatedDriver);
    }

    @PostMapping
    public ResponseEntity<DriverDto> createDriver(@RequestBody DriverDto driverDto){
        DriverDto createdDriver = driverService.createDriver(driverDto);
        return new ResponseEntity<>(createdDriver, HttpStatus.CREATED);
    }
}

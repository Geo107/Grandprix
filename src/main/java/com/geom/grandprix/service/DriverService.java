package com.geom.grandprix.service;

import com.geom.grandprix.dto.DriverDto;

import java.util.List;

public interface DriverService {
    void deleteDriver(Long driverId);
    List<DriverDto> getDrivers();
    DriverDto getDriver(Long driverId);
    DriverDto createDriver(DriverDto driverDto);
    DriverDto updateDriver(Long driverId, DriverDto driverDto);
}

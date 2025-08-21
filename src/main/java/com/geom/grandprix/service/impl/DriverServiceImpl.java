package com.geom.grandprix.service.impl;

import com.geom.grandprix.dto.DriverDto;
import com.geom.grandprix.entity.Driver;
import com.geom.grandprix.exception.ResourceNotFoundException;
import com.geom.grandprix.repository.DriverRepository;
import com.geom.grandprix.service.DriverService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DriverServiceImpl implements DriverService {
    private DriverRepository driverRepository;
    private ModelMapper modelMapper;
    @Override
    public void deleteDriver(Long driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new ResourceNotFoundException("Id Not Found"));
        driverRepository.delete(driver);
    }

    @Override
    public List<DriverDto> getDrivers() {
        List<Driver> drivers = driverRepository.findAll();
        return drivers.stream().map((driver) -> modelMapper.map(driver,DriverDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public DriverDto getDriver(Long driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new ResourceNotFoundException("Id Not Found"));
        return modelMapper.map(driver,DriverDto.class);
    }

    @Override
    public DriverDto createDriver(DriverDto driverDto) {
        Driver driver = modelMapper.map(driverDto,Driver.class);
        Driver savedDriver = driverRepository.save(driver);
        return modelMapper.map(savedDriver,DriverDto.class);
    }

    @Override
    public DriverDto updateDriver(Long driverId, DriverDto driverDto) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new ResourceNotFoundException("Id Not Found"));
        driver.setFirstname(driverDto.getFirstname());
        driver.setLastname(driverDto.getLastname());

        Driver updatedDriver = driverRepository.save(driver);
        return  modelMapper.map(updatedDriver,DriverDto.class);
    }
}

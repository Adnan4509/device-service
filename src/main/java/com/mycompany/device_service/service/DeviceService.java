package com.mycompany.device_service.service;

import com.mycompany.device_service.ReceivedData;
import com.mycompany.device_service.repository.DeviceRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeviceService {

    private final DeviceRepo deviceRepo;

    public ResponseEntity<Integer> handleReceiveData(ReceivedData receivedData) {
        log.info("received request is :" + receivedData);
        ReceivedData device = deviceRepo.save(receivedData);
        log.info("successfully saved to database with id {} " , device.getId());
        return ResponseEntity.ok(device.getId());
    }

    public List<ReceivedData> getAll() {
        log.info("sending the list of data from database to user");
        return deviceRepo.findAll();
    }


    public void deleteData(Integer id) {
        deviceRepo.deleteById(id);
        log.info("deleted device data with id {} " , id);
    }

    public ReceivedData getById(Integer id) {
        log.info("request received for device id {} ", id);
        return deviceRepo.findById(id).orElseThrow();
    }
}

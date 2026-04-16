package com.mycompany.device_service.service;

import com.mycompany.device_service.ReceivedData;
import com.mycompany.device_service.repository.DeviceRepo;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeviceService {

    private final DeviceRepo deviceRepo;

    public ResponseEntity<Integer> handleReceiveData(ReceivedData receivedData) {
        return ResponseEntity.ok(deviceRepo.save(receivedData).getId());
    }

    public List<ReceivedData> getAll() {
        return deviceRepo.findAll();
    }


    public void deleteData(Integer id) {
        deviceRepo.deleteById(id);
    }

    public ReceivedData getById(Integer id) {
        return deviceRepo.findById(id).orElseThrow();
    }
}

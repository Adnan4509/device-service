package com.mycompany.device_service.service;

import com.mycompany.device_service.ReceivedData;
import com.mycompany.device_service.repository.DeviceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeviceService {

    private final DeviceRepo deviceRepo;

    public ResponseEntity<Integer> handleReceiveData(ReceivedData receivedData) {
        return ResponseEntity.ok(deviceRepo.save(receivedData).getId());
    }
}

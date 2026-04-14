package com.mycompany.device_service.controller;

import com.mycompany.device_service.ReceivedData;
import com.mycompany.device_service.service.DeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/device_service")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @PostMapping
    public ResponseEntity<Integer> addData(@RequestBody ReceivedData receivedData) {
        return deviceService.handleReceiveData(receivedData);
    }
}

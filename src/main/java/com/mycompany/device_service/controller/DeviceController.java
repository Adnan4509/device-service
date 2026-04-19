package com.mycompany.device_service.controller;

import com.mycompany.device_service.ReceivedData;
import com.mycompany.device_service.RequireRoles;
import com.mycompany.device_service.service.DeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/device_service")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @RequireRoles({"ADMIN"})
    @PostMapping
    public ResponseEntity<Integer> addData(@RequestBody ReceivedData receivedData) {
        return deviceService.handleReceiveData(receivedData);
    }

    @GetMapping
    public ResponseEntity<List<ReceivedData>> getAll() {
        return ResponseEntity.ok(deviceService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReceivedData> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(deviceService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteData(@PathVariable Integer id) {
        deviceService.deleteData(id);
        return ResponseEntity.ok("movie deleted successfully with id : " + id);
    }
}

package com.mycompany.device_service.repository;

import com.mycompany.device_service.ReceivedData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceRepo extends JpaRepository<ReceivedData, Integer> {

}

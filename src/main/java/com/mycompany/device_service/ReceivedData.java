package com.mycompany.device_service;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
@Entity
public class ReceivedData {
    @NotBlank(message = "id cannot be blank")
    private Integer id;
    @NotEmpty(message = "name cannot be empty")
    private String name;
}

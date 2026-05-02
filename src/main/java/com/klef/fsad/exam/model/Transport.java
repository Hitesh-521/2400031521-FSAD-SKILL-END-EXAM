package com.klef.fsad.exam.model;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "transport")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transport {
    
    @Id
    @Column(nullable = false)
    private Long transportId;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private LocalDate date;
    
    @Column(nullable = false)
    private String status;
    
    @Column
    private String vehicleType;
    
    @Column
    private String route;
    
    @Column
    private double capacity;
    
    @Column
    private String driver;
    
    // Getters
    public Long getTransportId() {
        return transportId;
    }
    
    public String getName() {
        return name;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public String getStatus() {
        return status;
    }
    
    public String getVehicleType() {
        return vehicleType;
    }
    
    public String getRoute() {
        return route;
    }
    
    public double getCapacity() {
        return capacity;
    }
    
    public String getDriver() {
        return driver;
    }
    
    // Setters
    public void setTransportId(Long transportId) {
        this.transportId = transportId;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }
    
    public void setRoute(String route) {
        this.route = route;
    }
    
    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }
    
    public void setDriver(String driver) {
        this.driver = driver;
    }
}

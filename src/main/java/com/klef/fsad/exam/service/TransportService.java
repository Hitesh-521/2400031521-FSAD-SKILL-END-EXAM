package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TransportService {
    
    @Autowired
    private TransportRepository transportRepository;
    
    public Transport addTransport(Transport transport) {
        if (transport.getTransportId() == null) {
            throw new IllegalArgumentException("Transport ID must not be null");
        }
        return transportRepository.save(transport);
    }
    
    public List<Transport> getAllTransports() {
        return transportRepository.findAll();
    }
    
    public Optional<Transport> getTransportById(Long id) {
        return transportRepository.findById(id);
    }
    
    public void deleteTransport(Long id) {
        transportRepository.deleteById(id);
    }
    
    public List<Transport> getTransportByStatus(String status) {
        return transportRepository.findByStatus(status);
    }
    
    public String getAISuggestion(Transport transport) {
        // Simple AI logic for transport optimization
        StringBuilder suggestion = new StringBuilder();
        
        if ("Pending".equalsIgnoreCase(transport.getStatus())) {
            suggestion.append("✓ Status is Pending - Ready for dispatch with driver: ").append(transport.getDriver());
        }
        
        if (transport.getCapacity() > 5000) {
            suggestion.append(" | High capacity vehicle detected (").append(transport.getCapacity())
                    .append(" units) - Suitable for bulk transport");
        }
        
        if ("Active".equalsIgnoreCase(transport.getStatus())) {
            suggestion.append(" | This transport is currently Active. Ensure real-time tracking is enabled");
        }
        
        if (suggestion.length() == 0) {
            suggestion.append("Transport status: ").append(transport.getStatus())
                    .append(" | Vehicle: ").append(transport.getVehicleType());
        }
        
        return suggestion.toString();
    }
}

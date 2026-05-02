package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/transports")
@CrossOrigin(origins = "*")
public class TransportController {
    
    @Autowired
    private TransportService transportService;
    
    @PostMapping
    public ResponseEntity<?> addTransport(@RequestBody Transport transport) {
        try {
            Transport savedTransport = transportService.addTransport(transport);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedTransport);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Transport>> getAllTransports() {
        List<Transport> transports = transportService.getAllTransports();
        return ResponseEntity.ok(transports);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getTransportById(@PathVariable Long id) {
        Optional<Transport> transport = transportService.getTransportById(id);
        if (transport.isPresent()) {
            return ResponseEntity.ok(transport.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTransport(@PathVariable Long id) {
        Optional<Transport> transport = transportService.getTransportById(id);
        if (transport.isPresent()) {
            transportService.deleteTransport(id);
            return ResponseEntity.ok(Map.of("message", "Transport deleted successfully"));
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Transport>> getTransportByStatus(@PathVariable String status) {
        List<Transport> transports = transportService.getTransportByStatus(status);
        return ResponseEntity.ok(transports);
    }
    
    @PostMapping("/{id}/suggestion")
    public ResponseEntity<?> getAISuggestion(@PathVariable Long id) {
        Optional<Transport> transport = transportService.getTransportById(id);
        if (transport.isPresent()) {
            String suggestion = transportService.getAISuggestion(transport.get());
            return ResponseEntity.ok(Map.of("suggestion", suggestion, "transport", transport.get()));
        }
        return ResponseEntity.notFound().build();
    }
}

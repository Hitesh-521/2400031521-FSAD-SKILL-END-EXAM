package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Transport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransportRepository extends JpaRepository<Transport, Long> {
    List<Transport> findByStatus(String status);
    List<Transport> findByName(String name);
}

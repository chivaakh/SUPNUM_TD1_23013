package com.example.server_monitoring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.server_monitoring.model.Server;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
}
package com.pwzt.fila.espera.infrastruct.repository;

import com.pwzt.fila.espera.infrastruct.entity.History;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HistoryRepositry extends JpaRepository<History, UUID> {}

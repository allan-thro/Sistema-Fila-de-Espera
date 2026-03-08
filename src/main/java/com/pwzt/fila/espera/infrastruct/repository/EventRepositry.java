package com.pwzt.fila.espera.infrastruct.repository;

import com.pwzt.fila.espera.infrastruct.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventRepositry extends JpaRepository<Event, UUID> {}

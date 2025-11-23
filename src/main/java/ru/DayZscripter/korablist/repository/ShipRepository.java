package ru.DayZscripter.korablist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.DayZscripter.korablist.model.Ship;

public interface ShipRepository extends JpaRepository<Ship, Long> {
}

// JpaRepository предоставляет CRUD методы автоматически. (CREATE,READ,UPDATE,DELETE)

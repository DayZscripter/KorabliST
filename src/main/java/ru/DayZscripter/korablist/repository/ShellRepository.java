package ru.DayZscripter.korablist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.DayZscripter.korablist.model.Shell;

public interface ShellRepository extends JpaRepository<Shell, Long> {
}

// JpaRepository предоставляет CRUD методы автоматически. (CREATE,READ,UPDATE,DELETE)

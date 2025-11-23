package ru.DayZscripter.korablist.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.DayZscripter.korablist.model.Ship;
import ru.DayZscripter.korablist.repository.ShipRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ShipService {
    private final ShipRepository shipRepository;

    @Autowired
    public ShipService(ShipRepository shipRepository) {
        this.shipRepository = shipRepository;
    }

    public List<Ship> getAllShips() {
        return shipRepository.findAll();
    }

    public Optional<Ship> getShipById(Long id) {
        return shipRepository.findById(id);
    }
}

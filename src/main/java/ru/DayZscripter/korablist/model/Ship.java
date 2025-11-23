package ru.DayZscripter.korablist.model;

import jakarta.persistence.*;
import ru.DayZscripter.korablist.model.Shell;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Ship {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String nation;
    private String shipClass;

    @OneToMany(mappedBy = "ship", cascade = CascadeType.ALL)
    private List<Shell> shells = new ArrayList<>();

    // Геттеры, сеттеры и конструкторы
}

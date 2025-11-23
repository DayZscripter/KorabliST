package ru.DayZscripter.korablist.model;

import jakarta.persistence.*;
import ru.DayZscripter.korablist.model.Shell;

@Entity
public class ArmorPenetration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int distance; //дистанция в метрах
    private double value; //пробитие в мм

    @ManyToOne
    @JoinColumn(name = "shell_id")
    private Shell shell;

    //геттеры и сеттеры
}

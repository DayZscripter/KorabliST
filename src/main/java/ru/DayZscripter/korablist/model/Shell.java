package ru.DayZscripter.korablist.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity                                           // натация JPA помечает класс как сущность для хранения таблице БД.
public class Shell {
    @Id                                           // определяет первичный ключ
    @GeneratedValue(strategy = GenerationType.IDENTITY) // определяет стратег. генерации ID (автоинкремент,послед-ти)
    private Long id;

    private double caliber; // Калибр в мм
    private String type;    // Тип снаряда (ББ, ОФ и т.д.)

    @ManyToOne // связь многие к одному. например заказы и пользователь.
    @JoinColumn(name = "ship_id") // указывает столбц для внешнего ключа и связей
    private Ship ship;

    @OneToMany(mappedBy = "shell", cascade = CascadeType.ALL) // связь один ко многин. напр. пользователь и заказы.
    private List<ArmorPenetration> penetrations = new ArrayList<>();

    // Геттеры, сеттеры
}

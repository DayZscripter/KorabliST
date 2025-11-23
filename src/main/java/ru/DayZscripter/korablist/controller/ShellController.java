package ru.DayZscripter.korablist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.DayZscripter.korablist.repository.ShellRepository;

@Controller
public class ShellController { // контроллер для отображения страницы.
    private final ShellRepository shellRepository;

    public ShellController(ShellRepository shellRepository) {
        this.shellRepository = shellRepository;
    }

    @GetMapping("/ships")
    public String showShips(Model model) { // Model UI??
        model.addAttribute("shells", shellRepository.findAll());
                return "ships"; // // Имя шаблона Thymeleaf (ships.html)
    }
}

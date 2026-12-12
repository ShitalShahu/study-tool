package com.example.studytool;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final StudySetStore store;

    public HomeController(StudySetStore store) {
        this.store = store;
    }

    @GetMapping("/")
    public String home(Model model) throws IOException {
        model.addAttribute("sets", store.list());
        return "home";
    }

    @PostMapping("/create")
    public String create(@RequestParam String notes,
                         @RequestParam String language,
                         @RequestParam(defaultValue = "") String setName,
                         Model model) throws IOException {
        List<Flashcard> cards = parseNotes(notes);
        if (cards.isEmpty()) {
            model.addAttribute("error", notes.isBlank()
                    ? "Please enter some notes first."
                    : "No valid lines found. Use one line per note: word - meaning");
            model.addAttribute("notes", notes);
            model.addAttribute("language", language);
            model.addAttribute("sets", store.list());
            return "home";
        }
        if (!setName.isBlank()) {
            store.save(setName, language, notes);
        }
        model.addAttribute("language", language);
        model.addAttribute("cards", cards);
        return "result";
    }

    @PostMapping("/delete/{name}")
    public String delete(@PathVariable String name) throws IOException {
        store.delete(name);
        return "redirect:/";
    }

    @GetMapping("/set/{name}")
    public String open(@PathVariable String name, Model model) throws IOException {
        String[] data = store.load(name);
        if (data == null) {
            return "redirect:/";
        }
        model.addAttribute("language", data[0]);
        model.addAttribute("cards", parseNotes(data[1]));
        return "result";
    }

    private List<Flashcard> parseNotes(String notes) {
        List<Flashcard> cards = new ArrayList<>();
        for (String line : notes.split("\\R")) {
            int i = line.indexOf('-');
            if (i <= 0) {
                continue; // skip lines without a usable "word - meaning"
            }
            String question = line.substring(0, i).trim();
            String answer = line.substring(i + 1).trim();
            if (!question.isEmpty() && !answer.isEmpty()) {
                cards.add(new Flashcard(question, answer));
            }
        }
        return cards;
    }
}
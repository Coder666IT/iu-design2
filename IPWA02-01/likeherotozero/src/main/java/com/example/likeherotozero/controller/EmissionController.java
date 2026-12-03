package com.example.likeherotozero.controller;

import com.example.likeherotozero.model.EmissionRecord;
import com.example.likeherotozero.repository.EmissionRepository;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmissionController {

    private final EmissionRepository repository;

    public EmissionController(EmissionRepository repository) {
        this.repository = repository;
    }

 // Öffentliche Startseite
    @GetMapping("/")
    public String index(
            @RequestParam(name = "country", required = false)
            String country,
            Model model) {

        model.addAttribute(
                "countries",
                repository.findAllDistinctCountries()
        );

        model.addAttribute("selectedCountry", country);

        if (country != null && !country.isBlank()) {

            model.addAttribute(
                    "latestRecord",
                    repository.findFirstByCountryNameOrderByYearDesc(country)
                            .orElse(null)
            );
        }

        return "index";
    }

    // Adminbereich
    @GetMapping("/admin")
    public String admin(Model model) {

        prepareAdminModel(model);

        return "admin";
    }

    // Neuen Datensatz speichern
    @PostMapping("/admin/save")
    public String saveRecord(
            @Valid @ModelAttribute("newRecord")
            EmissionRecord newRecord,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            prepareAdminModel(model);
            return "admin";
        }

        EmissionRecord record = new EmissionRecord(
                newRecord.getCountryName(),
                newRecord.getYear(),
                newRecord.getCo2Kt()
        );

        repository.save(record);

        return "redirect:/admin";
    }

    // Datensatz bearbeiten
    @GetMapping("/admin/edit/{id}")
    public String editRecord(
            @PathVariable Long id,
            Model model) {

        EmissionRecord record = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Datensatz nicht gefunden: " + id));

        model.addAttribute("editRecord", record);

        prepareAdminModel(model);

        return "admin";
    }

    // Änderungen speichern
    @PostMapping("/admin/update")
    public String updateRecord(
            @Valid @ModelAttribute("editRecord")
            EmissionRecord editRecord,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            prepareAdminModel(model);
            return "admin";
        }

        if (editRecord.getId() == null) {
            throw new IllegalArgumentException(
                    "Die Datensatz-ID fehlt.");
        }

        EmissionRecord existingRecord = repository
                .findById(editRecord.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Datensatz nicht gefunden: "
                                        + editRecord.getId()));

        existingRecord.setCountryName(
                editRecord.getCountryName());

        existingRecord.setYear(
                editRecord.getYear());

        existingRecord.setCo2Kt(
                editRecord.getCo2Kt());

        repository.save(existingRecord);

        return "redirect:/admin";
    }

    // Datensatz löschen
    @PostMapping("/admin/delete/{id}")
    public String deleteRecord(@PathVariable Long id) {

        repository.deleteById(id);

        return "redirect:/admin";
    }

    // Gemeinsame Vorbereitung der Adminseite
    private void prepareAdminModel(Model model) {

        model.addAttribute(
                "records",
                repository.findAllByOrderByCountryNameAscYearDesc()
        );

        model.addAttribute(
                "newRecord",
                new EmissionRecord()
        );
    }
}
package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Passport;
import org.hartford.mappingsdemo.model.Person;
import org.hartford.mappingsdemo.service.PassportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passports")
public class PassportController {

    @Autowired
    PassportService ps;

    @PostMapping
    public Passport addPassport(@RequestBody Passport passport){
        return ps.addPassport(passport);
    }

    @GetMapping
    public List<Passport> getAllPassports(){
        return ps.findAll();
    }

    @GetMapping("/{id}")
    public Passport getPassportById(@PathVariable Long id){
        return ps.findById(id);
    }

    @GetMapping("/person/{id}")
    public Person getPersonByPassportId(@PathVariable Long id){
        return ps.getPersonByPassportId(id);
    }

    @PutMapping("/bind/{passportId}/{personId}")
    public Passport bindPersonToPassport(@PathVariable Long passportId, @PathVariable Long personId){
        return ps.bindPersonToPassport(passportId, personId);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        ps.deleteByPassportId(id);
    }
}

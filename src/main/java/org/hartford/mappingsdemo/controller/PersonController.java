package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Passport;
import org.hartford.mappingsdemo.model.Person;
import org.hartford.mappingsdemo.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {
    @Autowired
    PersonService ps;

    @PostMapping
    public Person addPerson(@RequestBody Person person){
        return ps.addPerson(person);
    }

    @GetMapping
    public List<Person> findAllPersons(){
        return ps.findAll();
    }

    @GetMapping("/{id}")
    public Person findById(@PathVariable Long id){
        return ps.findById(id);
    }

    @GetMapping("/passport/{id}")
    public Passport getPassportByPersonId(@PathVariable Long id){
        return ps.getPassportByPersonId(id);
    }

    @PutMapping("/bind/{personId}/{passportId}")
    public Passport bindPassportToPerson(@PathVariable Long personId, @PathVariable Long passportId){
        return ps.bindPassportToPerson(personId, passportId);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        ps.deleteByPersonId(id);
    }
}

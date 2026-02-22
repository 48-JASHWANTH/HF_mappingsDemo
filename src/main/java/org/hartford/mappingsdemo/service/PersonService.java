package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Passport;
import org.hartford.mappingsdemo.model.Person;
import org.hartford.mappingsdemo.repository.PassportRepository;
import org.hartford.mappingsdemo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    @Autowired
    PersonRepository pr;

    @Autowired
    PassportRepository pr1;

    public List<Person> findAll(){
        return pr.findAll();
    }

    public Person findById(Long id){
        return pr.findById(id).orElse(null);
    }

    public Person addPerson(Person person){
        return pr.save(person);
    }

    public Passport getPassportByPersonId(Long id){
        Person person = pr.findById(id).orElse(null);
        return person.getPassport();
    }

    public Passport bindPassportToPerson(Long personId, Long passportId){
        Person person = pr.findById(personId).orElseThrow(()->new RuntimeException("Invalid idd"));
        Passport passport = pr1.findById(passportId).orElseThrow(()->new RuntimeException("Invalid idd"));
//        person.setPassport(passport);
        passport.setPerson(person);
        return pr1.save(passport);
    }

    public void deleteByPersonId(Long personId){
        pr.deleteById(personId);
    }
}

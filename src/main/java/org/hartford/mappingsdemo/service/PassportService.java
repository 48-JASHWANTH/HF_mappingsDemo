package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Passport;
import org.hartford.mappingsdemo.model.Person;
import org.hartford.mappingsdemo.repository.PassportRepository;
import org.hartford.mappingsdemo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassportService {
    @Autowired
    private PassportRepository pr;

    @Autowired
    private PersonRepository pr1;
    public List<Passport> findAll(){
        return pr.findAll();
    }

    public Passport findById(Long id){
        return pr.findById(id).orElseThrow(()->new RuntimeException("Invalid Id"));
    }

    public Passport addPassport(Passport passport){
        Person p = passport.getPerson();
        if(p == null) {
            return pr.save(passport);
        }
        p = pr1.save(p);
        passport.setPerson(p);
        return pr.save(passport);
    }

    public Person getPersonByPassportId(Long id){
        Passport passport = pr.findById(id).orElseThrow(()->new RuntimeException("Invalid idd"));
        return passport.getPerson();
    }

    public Passport bindPersonToPassport(Long passportId, Long personId){
        Passport passport = pr.findById(passportId).orElseThrow(()->new RuntimeException("Invalid idd"));
        Person person = pr1.findById(personId).orElseThrow(()->new RuntimeException("Invalid idd"));
        passport.setPerson(person);
        return pr.save(passport);
    }

    public void deleteByPassportId(Long passportId){
        pr.deleteById(passportId);
    }
}

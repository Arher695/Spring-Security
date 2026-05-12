package com.example.SpringDataJPA.controller;


import com.example.SpringDataJPA.entity.Person;
import com.example.SpringDataJPA.repository.PersonRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // GET /persons/by-city?city=Moscow
    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam String city) {
        return personRepository.findByCityOfLivingIgnoreCase(city);
    }

    // GET /persons/younger-than?age=30
    @GetMapping("/younger-than")
    public List<Person> getPersonsYoungerThan(@RequestParam int age) {
        return personRepository.findByAgeLessThanOrderByAgeAsc(age);
    }

    // GET /persons/find?name=Ivan&surname=Ivanov
    @GetMapping("/find")
    public Optional<Person> findPersonByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {
        return personRepository.findByNameAndSurname(name, surname);
    }

    // GET /persons — все записи
    @GetMapping
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }
}
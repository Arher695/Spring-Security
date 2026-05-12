package com.example.SpringDataJPA.repository;


import com.example.SpringDataJPA.entity.Person;
import com.example.SpringDataJPA.entity.PersonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    // Все люди в указанном городе (без учёта регистра)
    List<Person> findByCityOfLivingIgnoreCase(String city);

    // Люди младше возраста, отсортированы по возрасту
    List<Person> findByAgeLessThanOrderByAgeAsc(int age);

    // Поиск по имени и фамилии → Optional
    Optional<Person> findByNameAndSurname(String name, String surname);
}
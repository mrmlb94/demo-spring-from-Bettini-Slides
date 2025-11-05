package com.example.fly.repository;


import com.example.fly.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


//
//public interface PersonRepository extends JpaRepository<Person, Long> {
//}


public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByLastNameOrderByFirstName(String lastName);
}

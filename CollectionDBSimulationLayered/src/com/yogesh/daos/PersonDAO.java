package com.yogesh.daos;

import java.util.List;

import com.yogesh.models.Person;

public interface PersonDAO {
void addPerson (Person person);
Person getPersonById(int id);
List<Person> getAllPersons();
boolean updatePerson(Person person);
boolean deletePerson(int id);
}

package com.yogesh.services;

import java.util.List;

import com.yogesh.models.Person;

public interface PersonService {
void addPerson(Person person);

Person findPerson (int id);
List<Person> listAll();
boolean updatePerson(Person person);
boolean deletePerson(int id);

void sortById();
void sortByIdDesc();
void sortByFirstNameAsc();
void sortByFirstNameDesc();
}

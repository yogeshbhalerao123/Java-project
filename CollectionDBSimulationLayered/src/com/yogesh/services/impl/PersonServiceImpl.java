package com.yogesh.services.impl;

import java.util.Collections;
import java.util.List;

import com.yogesh.daos.PersonDAO;
import com.yogesh.models.Person;
import com.yogesh.services.PersonService;
import com.yogesh.Comparator.FirstNameComparator;
public class PersonServiceImpl implements PersonService {
 private PersonDAO dao;
 
 public PersonServiceImpl(PersonDAO dao)
 {
	 this.dao=dao;
 }
	@Override
	public void addPerson(Person person) {
		// TODO Auto-generated method stub
      dao.addPerson(person);
	}

	@Override
	public Person findPerson(int id) {
		// TODO Auto-generated method stub
		return dao.getPersonById(id);
	}

	@Override
	public List<Person> listAll() {
		// TODO Auto-generated method stub
		return dao.getAllPersons();
	}

	@Override
	public boolean updatePerson(Person person) {
		// TODO Auto-generated method stub
		return dao.updatePerson(person);
		
	}

	@Override
	public boolean deletePerson(int id) {
		// TODO Auto-generated method stub
		return dao.deletePerson(id);
	}

	@Override
	public void sortById() {
		// TODO Auto-generated method stub
		Collections.sort(listAll());
		System.out.println(listAll());

	}

	@Override
	public void sortByIdDesc() {
		// TODO Auto-generated method stub
		Collections.sort(listAll(),Collections.reverseOrder());
		System.out.println(listAll());
	}

	@Override
	public void sortByFirstNameAsc() {
		// TODO Auto-generated method stub
		Collections.sort(listAll(),new FirstNameComparator());
		System.out.println(listAll());

	}

	@Override
	public void sortByFirstNameDesc() {
		// TODO Auto-generated method stub
		Collections.sort(listAll(),Collections.reverseOrder(new FirstNameComparator()));
		System.out.println(listAll());
	}

}

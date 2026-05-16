package com.yogesh.daos.impl;

import java.util.LinkedList;
import java.util.List;

import com.yogesh.daos.PersonDAO;
import com.yogesh.models.Person;

public class PersonDAOImpl implements PersonDAO {
   
	private List<Person> db;
	public PersonDAOImpl()
	{
		db= new LinkedList<Person>();
	}
	@Override
	public void addPerson(Person person) {
		// TODO Auto-generated method stub
		db.add(person);
	}

	@Override
	public Person getPersonById(int id) {
		// TODO Auto-generated method stub
		for(Person person :db)
		{
			if(person.getId()==id)
				return person;
		}
		return null;
	}

	@Override
	public List<Person> getAllPersons() {
		// TODO Auto-generated method stub
		return db;
	}

	@Override
	public boolean updatePerson(Person updated) {
	for(Person person : db)
	{
		if(person.getId()==updated.getId())
		{
			person.setFirstName(updated.getFirstName());
			person.setLastName(updated.getLastName());
			person.setAge(updated.getAge());
			return true;
		}
			
	}
		return false;
	}

	@Override
	public boolean deletePerson(int id) {
		// TODO Auto-generated method stub
		for(int i=0;i<db.size();i++)
		{
			if(db.get(i).getId()==id)
			{
				db.remove(i);
				return true;
			}
		}
		return false;
	}

}

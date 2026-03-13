package com.addressbook.repository;

import java.util.List;

import com.addressbook.model.Contact;

public interface ContactRepository {
	void save(Contact contact);

	List<Contact> findAll();

	Contact findById(int id);

	void update(int id, Contact contact);

	void delete(int id);
}

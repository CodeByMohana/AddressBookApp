package com.addressbook.service;

import java.util.List;

import com.addressbook.dto.ContactDTO;
import com.addressbook.model.Contact;

public interface ContactService {
	void createContact(ContactDTO dto);

	List<Contact> getAllContacts();

	Contact getContactById(int id);

	void updateContact(int id, ContactDTO dto);

	void deleteContact(int id);
}

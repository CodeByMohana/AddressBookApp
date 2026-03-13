package com.addressbook.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.addressbook.dto.ContactDTO;
import com.addressbook.model.Contact;
import com.addressbook.repository.ContactRepository;

@Service
public class ContactServiceImpl implements ContactService {

	private final ContactRepository repository;

	public ContactServiceImpl(ContactRepository repository) {
		this.repository = repository;
	}

	// CREATE
	@Override
	public void createContact(ContactDTO dto) {

		Contact contact = new Contact(dto.getFirstName(), dto.getLastName(), dto.getAddress(), dto.getCity(),
				dto.getState(), dto.getZip(), dto.getPhone(), dto.getEmail());

		repository.save(contact);
	}

	// READ ALL
	@Override
	public List<Contact> getAllContacts() {
		return repository.findAll();
	}

	// READ ONE
	@Override
	public Contact getContactById(int id) {
		return repository.findById(id);
	}

	// UPDATE
	@Override
	public void updateContact(int id, ContactDTO dto) {

		Contact contact = new Contact(dto.getFirstName(), dto.getLastName(), dto.getAddress(), dto.getCity(),
				dto.getState(), dto.getZip(), dto.getPhone(), dto.getEmail());

		repository.update(id, contact);
	}

	// DELETE
	@Override
	public void deleteContact(int id) {
		repository.delete(id);
	}
}
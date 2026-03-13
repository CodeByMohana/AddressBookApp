package com.addressbook.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.addressbook.dto.ContactDTO;
import com.addressbook.model.Contact;
import com.addressbook.service.ContactService;

@RestController
@RequestMapping("/contacts")
public class ContactController {

	private final ContactService service;

	public ContactController(ContactService service) {
		this.service = service;
	}

	// CREATE
	@PostMapping
	public String createContact(@RequestBody ContactDTO dto) {
		service.createContact(dto);
		return "Contact created successfully";
	}

	// READ ALL
	@GetMapping
	public List<Contact> getAllContacts() {
		return service.getAllContacts();
	}

	// READ ONE
	@GetMapping("/{id}")
	public Contact getContact(@PathVariable int id) {
		return service.getContactById(id);
	}

	// UPDATE
	@PutMapping("/{id}")
	public String updateContact(@PathVariable int id, @RequestBody ContactDTO dto) {

		service.updateContact(id, dto);
		return "Contact updated successfully";
	}

	// DELETE
	@DeleteMapping("/{id}")
	public String deleteContact(@PathVariable int id) {

		service.deleteContact(id);
		return "Contact deleted successfully";
	}
}
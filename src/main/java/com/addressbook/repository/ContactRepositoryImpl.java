package com.addressbook.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.addressbook.model.Contact;

@Repository
public class ContactRepositoryImpl implements ContactRepository {
	private final JdbcTemplate jdbcTemplate;

	public ContactRepositoryImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public void save(Contact contact) {
		String sql = """
				INSERT INTO contacts
				(first_name, last_name, address, city, state, zip, phone, email)
				VALUES (?, ?, ?, ?, ?, ?, ?, ?)
				""";

		jdbcTemplate.update(sql, contact.getFirstName(), contact.getLastName(), contact.getAddress(), contact.getCity(),
				contact.getState(), contact.getZip(), contact.getPhone(), contact.getEmail());
	}

	@Override
	public List<Contact> findAll() {
		String sql = "SELECt * FROM contacts";

		return jdbcTemplate.query(sql, (rs, rowNum) -> {

			Contact contact = new Contact();

			contact.setId(rs.getInt("id"));
			contact.setFirstName(rs.getString("first_name"));
			contact.setLastName(rs.getString("last_name"));
			contact.setAddress(rs.getString("address"));
			contact.setCity(rs.getString("city"));
			contact.setState(rs.getString("state"));
			contact.setZip(rs.getString("zip"));
			contact.setPhone(rs.getString("phone"));
			contact.setEmail(rs.getString("email"));

			return contact;
		});
	}

	@Override
	public Contact findById(int id) {
		String sql = "SELECt * FROM contacts WHERE id = ?";

		return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {

			Contact contact = new Contact();

			contact.setId(rs.getInt("id"));
			contact.setFirstName(rs.getString("first_name"));
			contact.setLastName(rs.getString("last_name"));
			contact.setAddress(rs.getString("address"));
			contact.setCity(rs.getString("city"));
			contact.setState(rs.getString("state"));
			contact.setZip(rs.getString("zip"));
			contact.setPhone(rs.getString("phone"));
			contact.setEmail(rs.getString("email"));

			return contact;
		}, id);
	}

	@Override
	public void update(int id, Contact contact) {

		String sql = """
				UPDATE contacts
				SET first_name = ?, last_name = ?, address = ?, city = ?,
				    state = ?, zip = ?, phone = ?, email = ?
				WHERE id = ?
				""";

		jdbcTemplate.update(sql, contact.getFirstName(), contact.getLastName(), contact.getAddress(), contact.getCity(),
				contact.getState(), contact.getZip(), contact.getPhone(), contact.getEmail(), id);
	}

	// DELETE
	@Override
	public void delete(int id) {

		String sql = "DELETE FROM contacts WHERE id = ?";

		jdbcTemplate.update(sql, id);
	}
}
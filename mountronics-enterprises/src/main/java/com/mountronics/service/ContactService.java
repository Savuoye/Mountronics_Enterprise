package com.mountronics.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mountronics.entity.Contact;
import com.mountronics.repository.ContactRepository;

@Service
public class ContactService {

	@Autowired
	private ContactRepository contactRepository;

	public Contact save(Contact contact) {
		return contactRepository.save(contact);
	}
}

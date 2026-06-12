package com.mountronics.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mountronics.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long>{

}

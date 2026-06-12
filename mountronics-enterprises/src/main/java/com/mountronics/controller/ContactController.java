package com.mountronics.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mountronics.entity.Contact;
import com.mountronics.service.ContactService;
@Controller
public class ContactController {

	@Autowired
	private ContactService contactService;
	
	@GetMapping("/contact")
	 public String contactPage(Model model) {
		model.addAttribute("contact", new Contact());
		 return "contact";
	 }
	 
	 @PostMapping("/contact/save")
	 public String saveContact(@ModelAttribute Contact contact) {
		 contactService.save(contact);
	 return "redirect:/contact?success=true";
//		 return "Saved Successfully";
	 }
}


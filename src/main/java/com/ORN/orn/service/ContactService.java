package com.ORN.orn.service;


import com.ORN.orn.dto.request.ContactRequest;
import com.ORN.orn.dto.response.ContactResponse;
import com.ORN.orn.model.Contact;
import com.ORN.orn.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public ContactResponse submitContact(ContactRequest request) {
        Contact contact = new Contact();
        contact.setName(request.getName());
        contact.setEmail(request.getEmail());
        contact.setMessage(request.getMessage());

        Contact saved = contactRepository.save(contact);

        return ContactResponse.builder()
                .message("Contact information submitted successfully!")
                .data(saved)
                .build();
    }
}

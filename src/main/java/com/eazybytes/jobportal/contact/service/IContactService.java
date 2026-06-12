package com.eazybytes.jobportal.contact.service;

import com.eazybytes.jobportal.dto.ContactRequestDto;

public interface IContactService {
    Boolean saveContact(ContactRequestDto contactRequestDto);
}

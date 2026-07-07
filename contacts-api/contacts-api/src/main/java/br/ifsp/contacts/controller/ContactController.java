package br.ifsp.contacts.controller;

import br.ifsp.contacts.dto.ContactDTO;
import br.ifsp.contacts.exception.ResourceNotFoundException;
import br.ifsp.contacts.model.Contact;
import br.ifsp.contacts.repository.ContactRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @GetMapping
    public Page<ContactDTO> getAllContacts(Pageable pageable) {
        return contactRepository.findAll(pageable).map(this::convertToDTO);
    }

    @GetMapping("/{id}")
    public ContactDTO getContactById(@PathVariable Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + id));
        return convertToDTO(contact);
    }
    
    @GetMapping("/search")
    public Page<ContactDTO> searchByNome(@RequestParam String name, Pageable pageable) {
        return contactRepository.findByNomeContainingIgnoreCase(name, pageable).map(this::convertToDTO);
    }

    @PostMapping
    public ContactDTO createContact(@Valid @RequestBody ContactDTO contactDTO) {
        Contact contact = new Contact(contactDTO.getNome(), contactDTO.getEmail(), contactDTO.getTelefone());
        Contact saved = contactRepository.save(contact);
        return convertToDTO(saved);
    }

    @PutMapping("/{id}")
    public ContactDTO updateContact(@PathVariable Long id, @Valid @RequestBody ContactDTO contactDTO) {
        Contact existingContact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + id));

        existingContact.setNome(contactDTO.getNome());
        existingContact.setEmail(contactDTO.getEmail());
        existingContact.setTelefone(contactDTO.getTelefone());

        Contact updated = contactRepository.save(existingContact);
        return convertToDTO(updated);
    }
    
    @PatchMapping("/{id}")
    public ContactDTO patchContact(@PathVariable Long id, @RequestBody Map<String, String> updates) {
        Contact existingContact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + id));

        if (updates.containsKey("nome")) {
            existingContact.setNome(updates.get("nome"));
        }
        if (updates.containsKey("telefone")) {
            existingContact.setTelefone(updates.get("telefone"));
        }
        if (updates.containsKey("email")) {
            existingContact.setEmail(updates.get("email"));
        }

        Contact updated = contactRepository.save(existingContact);
        return convertToDTO(updated);
    }

    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Long id) {
        contactRepository.deleteById(id);
    }
    
    private ContactDTO convertToDTO(Contact contact) {
        return new ContactDTO(contact.getId(), contact.getNome(), contact.getEmail(), contact.getTelefone());
    }
}

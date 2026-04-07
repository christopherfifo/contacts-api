package br.ifsp.contacts.controller;

import br.ifsp.contacts.model.Address;
import br.ifsp.contacts.model.Contact;
import br.ifsp.contacts.repository.AddressRepository;
import br.ifsp.contacts.repository.ContactRepository;
import jakarta.validation.Valid; // IMPORTANTE: Importação para a validação
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Classe responsável por mapear as rotas/endpoints relacionados
 * aos contatos.
 */
@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private AddressRepository addressRepository;

    /**
     * Método para obter todos os contatos.
     * GET /api/contacts
     */
    @GetMapping
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    /**
     * Endpoint para buscar contatos por nome.
     * GET /api/contacts/search?name=João
     */
    @GetMapping("/search")
    public List<Contact> searchByNome(@RequestParam String name) {
        return contactRepository.findByNome(name);
    }

    /**
     * Método para obter um contato específico pelo seu ID.
     * GET /api/contacts/{id}
     */
    @GetMapping("/{id}")
    public Contact getContactById(@PathVariable Long id) {
        return contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado: " + id));
    }

    /**
     * Método para criar um novo contato com validação.
     * O @Valid ativa as anotações feitas na classe Contact.
     */
    @PostMapping
    public Contact createContact(@Valid @RequestBody Contact contact) {
        return contactRepository.save(contact);
    }

    /**
     * Método para atualizar um contato existente com validação.
     */
    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable Long id, @Valid @RequestBody Contact updatedContact) {
        Contact existingContact = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado: " + id));

        existingContact.setNome(updatedContact.getNome());
        existingContact.setTelefone(updatedContact.getTelefone());
        existingContact.setEmail(updatedContact.getEmail());

        return contactRepository.save(existingContact);
    }

    /**
     * Método para atualização parcial de um contato.
     */
    @PatchMapping("/{id}")
    public Contact patchContact(@PathVariable Long id, @RequestBody Contact partialContact) {
        Contact existingContact = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado: " + id));

        // Agora o 'partialContact.getNome()' pode ser nulo sem causar erro 400
        if (partialContact.getNome() != null) {
            existingContact.setNome(partialContact.getNome());
        }

        if (partialContact.getTelefone() != null) {
            existingContact.setTelefone(partialContact.getTelefone());
        }

        if (partialContact.getEmail() != null) {
            existingContact.setEmail(partialContact.getEmail());
        }

        return contactRepository.save(existingContact);
    }
    /**
     * Lista todos os endereços de um contato específico.
     * GET /api/contacts/{id}/addresses
     */
    @GetMapping("/{id}/addresses")
    public List<Address> getAddressesByContact(@PathVariable Long id) {
        if (!contactRepository.existsById(id)) {
            throw new RuntimeException("Contato não encontrado");
        }
        return addressRepository.findByContactId(id);
    }

    /**
     * Método para excluir um contato pelo ID.
     * DELETE /api/contacts/{id}
     */
    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Long id) {
        contactRepository.deleteById(id);
    }
}
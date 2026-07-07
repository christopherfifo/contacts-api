package br.ifsp.contacts.controller;

import br.ifsp.contacts.dto.AddressDTO;
import br.ifsp.contacts.exception.ResourceNotFoundException;
import br.ifsp.contacts.model.Address;
import br.ifsp.contacts.model.Contact;
import br.ifsp.contacts.repository.AddressRepository;
import br.ifsp.contacts.repository.ContactRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contacts/{contactId}/addresses")
public class AddressController {

    @Autowired
    private AddressRepository addressRepository;
    
    @Autowired
    private ContactRepository contactRepository;

    @GetMapping
    public Page<AddressDTO> getAddressesByContact(@PathVariable Long contactId, Pageable pageable) {
        if (!contactRepository.existsById(contactId)) {
            throw new ResourceNotFoundException("Contato não encontrado: " + contactId);
        }
        return addressRepository.findByContactId(contactId, pageable).map(this::convertToDTO);
    }

    @PostMapping
    public AddressDTO createAddress(@PathVariable Long contactId, @Valid @RequestBody AddressDTO addressDTO) {
        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado: " + contactId));
                
        Address address = new Address(addressDTO.getRua(), addressDTO.getCidade(), addressDTO.getEstado(), addressDTO.getCep());
        address.setContact(contact);
        
        Address saved = addressRepository.save(address);
        return convertToDTO(saved);
    }
    
    @PutMapping("/{addressId}")
    public AddressDTO updateAddress(@PathVariable Long contactId, @PathVariable Long addressId, @Valid @RequestBody AddressDTO addressDTO) {
        if (!contactRepository.existsById(contactId)) {
            throw new ResourceNotFoundException("Contato não encontrado: " + contactId);
        }
        
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Endereço não encontrado: " + addressId));
                
        address.setRua(addressDTO.getRua());
        address.setCidade(addressDTO.getCidade());
        address.setEstado(addressDTO.getEstado());
        address.setCep(addressDTO.getCep());
        
        Address updated = addressRepository.save(address);
        return convertToDTO(updated);
    }
    
    @DeleteMapping("/{addressId}")
    public void deleteAddress(@PathVariable Long contactId, @PathVariable Long addressId) {
        if (!contactRepository.existsById(contactId)) {
            throw new ResourceNotFoundException("Contato não encontrado: " + contactId);
        }
        addressRepository.deleteById(addressId);
    }

    private AddressDTO convertToDTO(Address address) {
        return new AddressDTO(address.getId(), address.getRua(), address.getCidade(), address.getEstado(), address.getCep(), address.getContact().getId());
    }
}

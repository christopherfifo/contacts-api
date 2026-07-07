package br.ifsp.contacts.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDTO {
    private Long id;

    @NotBlank(message = "Rua é obrigatória")
    private String rua;

    private String numero;
    private String cidade;
    private Long contactId;

    public AddressDTO() {}

    public AddressDTO(Long id, String rua, String numero, String cidade, Long contactId) {
        this.id = id;
        this.rua = rua;
        this.numero = numero;
        this.cidade = cidade;
        this.contactId = contactId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRua() { return rua; }
    public void setRua(String rua) { this.rua = rua; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public Long getContactId() { return contactId; }
    public void setContactId(Long contactId) { this.contactId = contactId; }
}

package br.ifsp.contacts.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.ArrayList;

@Entity
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome não pode estar vazio")
    private String nome;

    @Size(min = 8, max = 15, message = "O telefone deve ter entre 8 e 15 caracteres")
    private String telefone;

    @Email(message = "O e-mail deve ter um formato válido")
    @NotBlank(message = "O e-mail é obrigatório")
    private String email;

    // --- CORREÇÃO AQUI ---
    // Os atributos devem ficar fora dos construtores
    @OneToMany(mappedBy = "contact", cascade = CascadeType.ALL)
    private List<Address> addresses = new ArrayList<>();

    public Contact() {}

    public Contact(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    // O método getter também deve ficar fora do construtor
    public List<Address> getAddresses() {
        return addresses;
    }
    // ---------------------

    // Getters e Setters originais
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
package com.example.bibliotecaapi.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.ArrayList;

public class UsuarioCadastroDTO {
    @NotBlank(message = "O cpf é obrigatório")
    private String cpf;

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "Informe um Email válido")
    private String email;

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = "A senha é obrigatória")
    @Size(min = 8, message = "A senha deve ter ao menos 8 caracteres")
    private String senha;

    private EnderecoDTO endereco;

    @Valid
    @NotEmpty(message = "Adicione ao menos um numero de telefone")
    private List<TelefoneDTO> telefones = new ArrayList<>();

//getters e setters

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public EnderecoDTO getEndereco() {
        return endereco;
    }

    public void setEndereco(EnderecoDTO endereco) {
        this.endereco = endereco;
    }

    public List<TelefoneDTO> getTelefones() {
        return telefones;
    }

    public void setTelefones(List<TelefoneDTO> telefones) {
        this.telefones = telefones;
    }
}

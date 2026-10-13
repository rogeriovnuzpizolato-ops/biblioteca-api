package com.example.bibliotecaapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "endereco")

public class Endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bairro;

    @Column(nullable = false)
    private String cidade;

    private String estado;

    @Column(nullable = false)
    private Integer cep;

    private Integer numero;

//    construtor vazio
    public Endereco(){

    }

//    getters e setters

   public String getCidade(){
        return cidade;
   }

   public void setCidade(String cidade){
        this.cidade = cidade;
   }

   public String getBairro(){
        return bairro;
   }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public Integer getCep() {
        return cep;
    }

    public void setCep(Integer cep) {
        this.cep = cep;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

}

package com.example.bibliotecaapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LivroCadastroDTO {

    @NotBlank(message = "O titulo é obrigatorio")
    private String titulo;

    @NotBlank(message = "O autor é obrigatorio")
    private String autor;

    @NotNull(message = "O ano de lançamento é obrigatorio")
    private Integer anoLancamento;

    @NotBlank(message = "O ISBN é obrigatorio")
    private String isbn;

    @NotNull(message = "O estoque não pode ser negativo")
    @Min(0)
    private Integer quantidadeEstoque;
}

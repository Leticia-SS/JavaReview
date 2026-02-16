package com.revisao.dto;

public class AlunoDTO {
    private String nome;
    private Long matricula;

    public AlunoDTO(String nome, Long matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = Long.valueOf(matricula);
    }

    @Override
    public String toString() {
        return "AlunoDTO{" +
                "nome= " + nome + '\'' +
                "matricula= " + matricula +
                "}";
    }
}

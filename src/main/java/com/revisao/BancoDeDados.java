package com.revisao;

import com.revisao.dto.AlunoDTO;

import java.util.List;

public class BancoDeDados {
    private List<Aluno> alunos = List.of(new Aluno("Leonardo", 123L, "9876"));

//    public List<AlunoDTO> findAlunos(){
//        for(aluno: getAlunos()){
//
//        }
//    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }
}

package com.revisao;

import com.revisao.dto.AlunoDTO;

import java.util.ArrayList;
import java.util.List;

public class BancoDeDados {
    private List<Aluno> alunos = List.of(new Aluno("Leonardo", 123L, "9876"));

    public List<AlunoDTO> findAlunos() {
        List<AlunoDTO> alunoDTOs = new ArrayList<>();
        List<Aluno> alunosTemp = getAlunos();
        for (Aluno aluno : alunosTemp) {
            AlunoDTO alunoDTO = new AlunoDTO(aluno.getNome(), aluno.getMatricula());
            alunoDTOs.add(alunoDTO);
        }
        return alunoDTOs;
    }

    private List<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }
}

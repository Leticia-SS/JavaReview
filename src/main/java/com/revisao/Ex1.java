package com.revisao;

import com.revisao.dto.AlunoDTO;

import java.util.List;

public class Ex1 {
    public static void main(String[] args) {
        BancoDeDados db = new BancoDeDados();
        List<AlunoDTO> alunos = db.findAlunos();
        for(AlunoDTO aluno: alunos){
            System.out.println(aluno);
        }
    }
}

package org.libertas;

import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        System.out.println("Teste CRUD");

        CursoDao dao = new CursoDao();

        // INSERT

        Curso c = new Curso();

        c.setNome("Java Avançado");
        c.setCarga_horaria(80);
        c.setModalidade("Online");
        c.setValor(899.90);

        dao.inserir(c);

        // SELECT

        LinkedList<Curso> cursos = dao.listar();

        for (Curso curso : cursos) {

            System.out.println(curso.getId_curso());
            System.out.println(curso.getNome());
            System.out.println(curso.getCarga_horaria());
            System.out.println(curso.getModalidade());
            System.out.println(curso.getValor());
            System.out.println("-------------------------");

        }

        // UPDATE

        Curso atualizar = new Curso();

        atualizar.setId_curso(1);
        atualizar.setNome("Java Completo");
        atualizar.setCarga_horaria(100);
        atualizar.setModalidade("Híbrido");
        atualizar.setValor(999.90);

        dao.atualizar(atualizar);

        // DELETE

        dao.excluir(2);

        System.out.println("Fim");

    }

}
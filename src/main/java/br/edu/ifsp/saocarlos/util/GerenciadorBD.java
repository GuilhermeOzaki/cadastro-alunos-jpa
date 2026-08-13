package br.edu.ifsp.saocarlos.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class GerenciadorBD {

    private static final EntityManagerFactory FACTORY =
            Persistence.createEntityManagerFactory("alunos");

    public static EntityManager obterConexao() {
        return FACTORY.createEntityManager();
    }
}

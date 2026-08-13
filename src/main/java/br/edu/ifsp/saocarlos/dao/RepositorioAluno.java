package br.edu.ifsp.saocarlos.dao;

import br.edu.ifsp.saocarlos.modelo.Aluno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

public class RepositorioAluno {

    private EntityManager em;

    public RepositorioAluno(EntityManager em) {
        this.em = em;
    }

    public void salvar(Aluno aluno) {
        this.em.persist(aluno);
    }

    public Aluno obterPorId(Long id) {
        return this.em.find(Aluno.class, id);
    }

    public void atualizar(Aluno aluno) {
        this.em.merge(aluno);
    }

    public void remover(Long id) {
        Aluno aluno = obterPorId(id);
        if (aluno != null) {
            this.em.remove(aluno);
        }
    }

    public List<Aluno> obterTodos() {
        Query query = this.em.createQuery("SELECT a FROM Aluno a ORDER BY a.nome");
        return query.getResultList();
    }

    public List<Aluno> buscarPorNome(String nome) {
        Query query = this.em.createQuery("SELECT a FROM Aluno a WHERE LOWER(a.nome) LIKE LOWER(:nome)");
        query.setParameter("nome", "%" + nome + "%");
        return query.getResultList();
    }

    public Aluno buscarPorRa(String ra) {
        try {
            Query query = this.em.createQuery("SELECT a FROM Aluno a WHERE a.ra = :ra");
            query.setParameter("ra", ra);
            return (Aluno) query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}

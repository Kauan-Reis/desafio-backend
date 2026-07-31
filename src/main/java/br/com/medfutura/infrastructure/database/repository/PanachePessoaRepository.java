package br.com.medfutura.infrastructure.database.repository;


import br.com.medfutura.infrastructure.database.entity.PessoaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;


import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PanachePessoaRepository implements PanacheRepository<PessoaEntity> {

    @Inject
    EntityManager entityManager;

    public Optional<PessoaEntity> findByApelido(String apelido) {
        return find("LOWER(apelido) = ?1", apelido.toLowerCase()).singleResultOptional();
    }

    public List<PessoaEntity> searchByTerm(String term) {
        String like = "%" + term.toLowerCase() + "%";

        return entityManager.createQuery(
                        "SELECT DISTINCT p FROM PessoaEntity p " +
                                "LEFT JOIN p.stack s " +
                                "WHERE LOWER(p.apelido) LIKE :term " +
                                "OR LOWER(p.nome) LIKE :term " +
                                "OR LOWER(s) LIKE :term " +
                                "ORDER BY p.nome ASC",
                        PessoaEntity.class)
                .setParameter("term", like)
                .getResultList();
    }
}

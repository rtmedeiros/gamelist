
package br.com.gamelist.gamelist.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gamelist.gamelist.model.Jogo;

// Repositório responsável pelo acesso aos dados dos jogos.
public interface JogoRepository extends JpaRepository<Jogo, Long> {

    // Busca jogos por título, plataforma e status.
    @Query("""
        SELECT j FROM Jogo j
        WHERE (:titulo IS NULL OR LOWER(j.titulo) LIKE LOWER(CONCAT('%', :titulo, '%')))
        AND (:plataforma IS NULL OR LOWER(j.plataforma) = LOWER(:plataforma))
        AND (:status IS NULL OR j.status = :status)
    """)
    List<Jogo> buscarComFiltros(
            @Param("titulo") String titulo,
            @Param("plataforma") String plataforma,
            @Param("status") String status,
            Sort ordenacao
    );

}

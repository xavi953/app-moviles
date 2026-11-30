package cl.duoc.reservaespaciosapi.repository;

import cl.duoc.reservaespaciosapi.model.EspacioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspacioJpaRepository extends JpaRepository<EspacioEntity, String> {}

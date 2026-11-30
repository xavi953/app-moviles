package cl.duoc.reservaespaciosapi.repository;

import cl.duoc.reservaespaciosapi.model.ReservaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaJpaRepository extends JpaRepository<ReservaEntity, Integer> {}

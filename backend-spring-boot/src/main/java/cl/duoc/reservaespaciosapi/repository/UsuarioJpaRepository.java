package cl.duoc.reservaespaciosapi.repository;

import cl.duoc.reservaespaciosapi.model.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, String> {}

package com.istec.cadastro_usuario.infrastructure.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.istec.cadastro_usuario.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;

public interface UsuarioRepository extends JpaRepository <Usuario, Integer> {
    
    //Optional é para dar ttratamento a excenções, para evitar que ocurra null pointer exception
    Optional<Usuario> findByEmail (String email); 
    @Transactional //se ouver qualquer erro não deleta
    void deleteByEmail(String email);

}

package com.istec.cadastro_usuario.business;

import org.springframework.stereotype.Service;

import com.istec.cadastro_usuario.infrastructure.entitys.Usuario;
import com.istec.cadastro_usuario.infrastructure.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService (UsuarioRepository repository){
        this.repository = repository;
    }

//Salvar Usuario
public void salvarUsuario (Usuario usuario){
    repository.saveAndFlush(usuario);
}

//buscar usuario por email
public Usuario busacrUsuarioPorEmail (String email){
    return repository.findByEmail(email).orElseThrow(
        () -> new RuntimeException ("Email não encontrado")
    );
}

//Deletar usuario por email
public void deltarUsuarioPorEamil(String email){
    repository.deleteByEmail(email);
}

public void ataulizarUsuarioPorId(Integer id, Usuario usuario){
    Usuario usuarioEntity = repository.findById(id).orElseThrow(
        () -> new RuntimeException ("Usuário não encontrado"));
    
        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null?
                        usuario.getEmail(): usuarioEntity.getEmail())
                .nome(usuario.getNome()!= null ? usuario.getNome() : 
                        usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();
        repository.saveAndFlush(usuarioAtualizado);
}


}

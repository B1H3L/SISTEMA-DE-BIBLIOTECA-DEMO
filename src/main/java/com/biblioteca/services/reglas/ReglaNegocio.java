package com.biblioteca.services.reglas;

import com.biblioteca.domain.Usuario;

public interface ReglaNegocio {

    void validar(Usuario usuario);

    String descripcion();
}

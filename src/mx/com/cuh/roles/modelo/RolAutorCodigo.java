package mx.com.cuh.roles.modelo;

import mx.com.cuh.roles.entidad.PersonaBase;

/**
 * Rol que encapsula responsabilidades de desarrollo y revision de codigo.
 */
public class RolAutorCodigo implements RolPersona {
    private final PersonaBase persona;
    private final String repositorioPrincipal;

    public RolAutorCodigo(PersonaBase persona, String repositorioPrincipal) {
        this.persona = persona;
        this.repositorioPrincipal = repositorioPrincipal;
    }

    public void publicarCambio(String rama, String resumen) {
        System.out.println("  [Rol AutorCodigo | Repo: " + repositorioPrincipal + "] "
                + persona.getNombreCompleto() + " (" + persona.getIdentificador() + ") "
                + "publica en rama '" + rama + "': " + resumen);
    }

    @Override
    public String getNombreRol() {
        return "AUTOR_CODIGO";
    }

    @Override
    public PersonaBase getPersona() {
        return persona;
    }
}

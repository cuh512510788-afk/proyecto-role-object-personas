package mx.com.cuh.roles.modelo;

import mx.com.cuh.roles.entidad.PersonaBase;

/**
 * Rol que encapsula responsabilidades de conduccion de talleres y asesoria tecnica.
 */
public class RolInstructorTaller implements RolPersona {
    private final PersonaBase persona;
    private final String cohorte;

    public RolInstructorTaller(PersonaBase persona, String cohorte) {
        this.persona = persona;
        this.cohorte = cohorte;
    }

    public void impartirSesion(String tema, int duracionMinutos) {
        System.out.println("  [Rol InstructorTaller | Cohorte: " + cohorte + "] "
                + persona.getNombreCompleto() + " imparte '" + tema + "' (" + duracionMinutos + " min).");
    }

    @Override
    public String getNombreRol() {
        return "INSTRUCTOR_TALLER";
    }

    @Override
    public PersonaBase getPersona() {
        return persona;
    }
}

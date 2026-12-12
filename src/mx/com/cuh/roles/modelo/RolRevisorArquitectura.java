package mx.com.cuh.roles.modelo;

import mx.com.cuh.roles.entidad.PersonaBase;

/**
 * Rol que encapsula responsabilidades de revision arquitectonica y criterios de diseno.
 */
public class RolRevisorArquitectura implements RolPersona {
    private final PersonaBase persona;
    private final String areaEvaluacion;

    public RolRevisorArquitectura(PersonaBase persona, String areaEvaluacion) {
        this.persona = persona;
        this.areaEvaluacion = areaEvaluacion;
    }

    public void aprobarDiseno(String modulo, String dictamen) {
        System.out.println("  [Rol RevisorArquitectura | Area: " + areaEvaluacion + "] "
                + persona.getNombreCompleto() + " evalúa módulo '" + modulo + "' -> " + dictamen);
    }

    @Override
    public String getNombreRol() {
        return "REVISOR_ARQUITECTURA";
    }

    @Override
    public PersonaBase getPersona() {
        return persona;
    }
}

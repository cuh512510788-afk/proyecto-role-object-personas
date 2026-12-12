package mx.com.cuh.roles.modelo;

import mx.com.cuh.roles.entidad.PersonaBase;

/**
 * Interfaz comun para todos los roles que puede asumir una persona
 * sin crear subclases de la entidad base.
 */
public interface RolPersona {
    String getNombreRol();
    PersonaBase getPersona();
}

package mx.com.cuh.roles.entidad;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import mx.com.cuh.roles.modelo.RolPersona;

/**
 * Entidad base que conserva su identidad (identificador, nombreCompleto y correo)
 * y administra roles activos de forma dinamica sin requerir subclases por combinacion.
 */
public class PersonaBase {
    private final String identificador;
    private final String nombreCompleto;
    private final String correo;
    private final Map<Class<? extends RolPersona>, RolPersona> rolesActivos = new LinkedHashMap<>();

    public PersonaBase(String identificador, String nombreCompleto, String correo) {
        this.identificador = identificador;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public <T extends RolPersona> void asignarRol(Class<T> tipoRol, T rol) {
        if (tipoRol != null && rol != null) {
            rolesActivos.put(tipoRol, rol);
        }
    }

    public <T extends RolPersona> void quitarRol(Class<T> tipoRol) {
        rolesActivos.remove(tipoRol);
    }

    public <T extends RolPersona> Optional<T> obtenerRol(Class<T> tipoRol) {
        RolPersona encontrado = rolesActivos.get(tipoRol);
        if (encontrado == null) {
            return Optional.empty();
        }
        return Optional.of(tipoRol.cast(encontrado));
    }

    public <T extends RolPersona> boolean tieneRol(Class<T> tipoRol) {
        return rolesActivos.containsKey(tipoRol);
    }

    public int cantidadRolesActivos() {
        return rolesActivos.size();
    }
}

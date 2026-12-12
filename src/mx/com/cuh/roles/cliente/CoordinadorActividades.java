package mx.com.cuh.roles.cliente;

import java.util.Optional;
import mx.com.cuh.roles.entidad.PersonaBase;
import mx.com.cuh.roles.modelo.RolAutorCodigo;
import mx.com.cuh.roles.modelo.RolInstructorTaller;
import mx.com.cuh.roles.modelo.RolRevisorArquitectura;

/**
 * Cliente que consulta los roles activos sobre una misma entidad PersonaBase
 * y ejecuta la operacion propia de cada rol asignado.
 */
public class CoordinadorActividades {

    public void ejecutarFlujoPersona(PersonaBase persona) {
        System.out.println("=================================================================");
        System.out.println("[Identidad] " + persona.getNombreCompleto()
                + " | ID: " + persona.getIdentificador()
                + " | Roles activos: " + persona.cantidadRolesActivos());

        Optional<RolAutorCodigo> autorOpt = persona.obtenerRol(RolAutorCodigo.class);
        autorOpt.ifPresent(rol -> rol.publicarCambio("feat/role-object", "Implementacion inicial de roles en Java"));

        Optional<RolRevisorArquitectura> revisorOpt = persona.obtenerRol(RolRevisorArquitectura.class);
        revisorOpt.ifPresent(rol -> rol.aprobarDiseno("modulo-roles", "APROBADO - Cumple separacion de responsabilidades"));

        Optional<RolInstructorTaller> instructorOpt = persona.obtenerRol(RolInstructorTaller.class);
        instructorOpt.ifPresent(rol -> rol.impartirSesion("Patron Role Object en Java", 60));

        System.out.println();
    }
}

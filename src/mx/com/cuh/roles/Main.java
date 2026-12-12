package mx.com.cuh.roles;

import mx.com.cuh.roles.cliente.CoordinadorActividades;
import mx.com.cuh.roles.entidad.PersonaBase;
import mx.com.cuh.roles.modelo.RolAutorCodigo;
import mx.com.cuh.roles.modelo.RolInstructorTaller;
import mx.com.cuh.roles.modelo.RolRevisorArquitectura;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("    DEMOSTRACION PATRON ROLE OBJECT - IDENTIDAD Y MÚLTIPLES ROLES ");
        System.out.println("=================================================================\n");

        CoordinadorActividades coordinador = new CoordinadorActividades();

        // Una misma persona con identidad estable asume tres roles simultaneamente
        PersonaBase persona = new PersonaBase(
            "PER-2026-01",
            "Mateo Navarro",
            "mateo.navarro@cuh.edu.mx"
        );

        persona.asignarRol(RolAutorCodigo.class,
                new RolAutorCodigo(persona, "github.com/cuh-proyecto/role-object-java"));
        persona.asignarRol(RolRevisorArquitectura.class,
                new RolRevisorArquitectura(persona, "Arquitectura y Patrones"));
        persona.asignarRol(RolInstructorTaller.class,
                new RolInstructorTaller(persona, "Ingenieria-2026-2"));

        coordinador.ejecutarFlujoPersona(persona);

        // Demostracion de remocion dinamica de un rol sin crear subclases
        System.out.println("[Actualizacion] Se retira el rol RolInstructorTaller de la misma identidad...");
        persona.quitarRol(RolInstructorTaller.class);
        System.out.println("[Verificacion] Tiene RolInstructorTaller? "
                + persona.tieneRol(RolInstructorTaller.class)
                + " | Roles restantes: " + persona.cantidadRolesActivos());
        coordinador.ejecutarFlujoPersona(persona);
    }
}

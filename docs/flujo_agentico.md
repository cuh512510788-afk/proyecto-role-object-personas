# Documentación del Flujo Agéntico de Desarrollo

## 1. Objetivo
Diseñar, implementar, modelar y documentar en Java un caso de uso con el patrón **Role Object** donde una misma identidad (`PersonaBase`) asume y ejecuta múltiples roles (`RolAutorCodigo`, `RolRevisorArquitectura`, `RolInstructorTaller`), cumpliendo con los criterios de aceptación y entregables en español.

## 2. Entradas
* Caso de uso: entidad base de persona con identidad estable que combina varios roles activos mediante objetos de rol separados.
* Criterios de aceptación: entidad base con identidad y administración de roles bajo `RolPersona`, encapsulación de cada rol sin subclases combinatorias, ejecución con múltiples roles activos y explicación en `README.md` de asignación/consulta y diferencia frente a `Strategy`.
* Restricciones de formato: código Java en español, diagramas UML exclusivamente en `.svg` dentro de `docs/uml/`, infografía en `.pdf` y documentación del flujo agéntico.

## 3. Pasos del Flujo de Trabajo
1. **Modelado de identidad y roles:** Definición de `PersonaBase`, `RolPersona`, `RolAutorCodigo`, `RolRevisorArquitectura` y `RolInstructorTaller`.
2. **Implementación en Java:** Codificación de `PersonaBase`, los roles concretos, `CoordinadorActividades` y `Main`.
3. **Diagramación UML en SVG:** Generación de `docs/uml/diagrama_clases.svg` y `docs/uml/diagrama_secuencia.svg`.
4. **Documentación e infografía:** Redacción de `README.md`, `docs/flujo_agentico.md` y creación de `docs/infografia_patron.pdf`.
5. **Verificación:** Revisión de compilación, ejecución de múltiples roles sobre una misma persona y control de formatos.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA (Gemini):** Diseño de arquitectura Role Object, generación de código Java y documentación técnica, y creación de diagramas SVG.
* **Entorno Python (`reportlab` / `zipfile`):** Generación de `docs/infografia_patron.pdf` y empaquetado del proyecto en `.zip`.
* **JDK (`javac` / `java`):** Compilación y verificación de ejecución en consola.

## 5. Archivos Generados
* `src/mx/com/cuh/roles/Main.java`
* `src/mx/com/cuh/roles/entidad/PersonaBase.java`
* `src/mx/com/cuh/roles/modelo/RolPersona.java`
* `src/mx/com/cuh/roles/modelo/RolAutorCodigo.java`
* `src/mx/com/cuh/roles/modelo/RolRevisorArquitectura.java`
* `src/mx/com/cuh/roles/modelo/RolInstructorTaller.java`
* `src/mx/com/cuh/roles/cliente/CoordinadorActividades.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana
* **Verificación de identidad y roles:** Se comprobó que `PersonaBase` conserva su identidad y gestiona roles mediante `asignarRol`, `quitarRol` y `obtenerRol` sin crear subclases.
* **Comprobación de ejecución:** Se verificó que una misma persona ejecuta sus roles activos y que retirar un rol actualiza su estado dinámicamente.
* **Revisión de entregables:** Se confirmó que los diagramas UML estén en `.svg`, la infografía en `.pdf` y los nombres/mensajes en español.

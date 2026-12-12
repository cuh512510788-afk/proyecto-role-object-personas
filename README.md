# Roles Opcionales sobre una Entidad — Patrón Role Object

## 1. Problema y Caso de Uso
En mi proyecto personal de ingeniería de software, una misma persona (`PersonaBase`) con identidad única (`identificador`, `nombreCompleto`, `correo`) puede desempeñar distintas responsabilidades según el contexto —por ejemplo, publicar cambios de código, revisar decisiones de arquitectura o impartir una sesión técnica—. Si se intenta representar cada combinación de responsabilidades mediante subclases (`PersonaAutoraRevisoraInstructora`), la jerarquía se vuelve rígida y obliga a crear nuevas subclases cada vez que alguien asume o deja un rol.

Este proyecto implementa en Java el patrón **Role Object** para mantener la identidad en `PersonaBase` y asociar roles independientes (`RolAutorCodigo`, `RolRevisorArquitectura`, `RolInstructorTaller`) que implementan `RolPersona`.

---

## 2. Patrón Aplicado: Asignación, Consulta y Diferencia con Strategy

### ¿Cómo se asignan y consultan los roles?
* **Asignación y remoción:** `PersonaBase` expone `asignarRol(Class<T>, T)` y `quitarRol(Class<T>)` sobre un mapa interno indexado por el tipo de rol (`Class<? extends RolPersona>`).
* **Consulta:** El cliente invoca `tieneRol(Class<T>)` u `obtenerRol(Class<T>)` (que devuelve un `Optional<T>`) para obtener la interfaz específica del rol deseado y ejecutar su operación propia sin acoplarse a subclases combinatorias.

### Diferencia frente al patrón Strategy
* **Role Object** asigna uno o varios **roles con responsabilidades y operaciones distintas** a una misma entidad (una persona puede ser a la vez autor de código, revisor de arquitectura e instructor), permitiendo añadir o quitar roles dinámicamente.
* **Strategy** define una familia de **algoritmos intercambiables para una misma tarea o punto de variación** (por ejemplo, distintos algoritmos de ordenamiento o cálculo de tarifas), donde el contexto suele delegar en una estrategia activa para resolver esa función.

---

## 3. Estructura de Carpetas
```text
proyecto-role-object-personas/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    └── mx/com/cuh/roles/
        ├── Main.java
        ├── cliente/
        │   └── CoordinadorActividades.java
        ├── entidad/
        │   └── PersonaBase.java
        └── modelo/
            ├── RolAutorCodigo.java
            ├── RolInstructorTaller.java
            ├── RolPersona.java
            └── RolRevisorArquitectura.java
```

---

## 4. Requisitos e Instrucciones de Ejecución
* **Requisitos:** Java Development Kit (JDK) 17 o superior. Sin dependencias externas.

### Compilación y Ejecución (Linux / macOS / Git Bash)
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out mx.com.cuh.roles.Main
```

### Compilación y Ejecución (Windows PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -d out "@sources.txt"
java -cp out mx.com.cuh.roles.Main
```

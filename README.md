# LectMoCity — Sistema de gestión bibliotecaria

Proyecto académico en Java que demuestra POO, MVC y patrones de diseño mediante una aplicación de gestión bibliotecaria.

## Requisitos
- JDK 17 o superior.
- Visual Studio Code con Extension Pack for Java o Eclipse.

## Ejecutar con Maven

1. Instala JDK 17 o superior y Apache Maven.
2. Abre la raíz del repositorio en una terminal.
3. Ejecuta las pruebas y compila:

```bash
mvn clean test package
```

4. Inicia la interfaz Swing:

```bash
mvn exec:java
```

También puedes abrir el proyecto en VS Code o Eclipse y ejecutar `lectmocity.Main`. `lectmocity.Main2` conserva una interfaz alternativa de demostración.

La compilación manual con `javac` también está disponible si no deseas utilizar Maven.

## Alcance y limitaciones
- Libros, usuarios y préstamos se almacenan en memoria y se pierden al cerrar la aplicación.
- `ConexionBD` es una fachada demostrativa: **no establece una conexión JDBC**.
- El rol del patrón Proxy es una simulación académica, no autenticación real ni un control de seguridad de producción.
- La versión actual agrega validaciones de dominio, rechazo de IDs duplicados y transiciones de estado verificables para préstamos y devoluciones.

Consulta [README_LectMoCity.md](README_LectMoCity.md) para la descripción de funcionalidades y patrones.

## Estado
Proyecto académico en mantenimiento. Las pruebas unitarias y la compilación Maven se ejecutan en GitHub Actions. Antes de considerarlo productivo, se requiere persistencia real, autenticación y validación integral.


## Pruebas automatizadas

`LibroTest` comprueba los estados disponible, prestado y reservado, además de las transiciones válidas y las validaciones del modelo. GitHub Actions ejecuta `mvn clean package` con JDK 17 en cada pull request.

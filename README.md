# LectMoCity — Sistema de gestión bibliotecaria

Proyecto académico en Java que demuestra POO, MVC y patrones de diseño mediante una aplicación de gestión bibliotecaria.

## Requisitos
- JDK 17 o superior.
- Visual Studio Code con Extension Pack for Java o Eclipse.

## Ejecutar
1. Abre la carpeta del proyecto en tu IDE.
2. Ejecuta `lectmocity.Main` para iniciar la interfaz Swing.
3. `lectmocity.Main2` conserva una interfaz alternativa de demostración.

Compilación desde la raíz (Linux/macOS):

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out lectmocity.Main
```

En Windows, puedes compilar desde el IDE o generar un archivo de fuentes y usar `javac -d out @sources.txt`.

## Alcance y limitaciones
- Libros, usuarios y préstamos se almacenan en memoria y se pierden al cerrar la aplicación.
- `ConexionBD` es una fachada demostrativa: **no establece una conexión JDBC**.
- El rol del patrón Proxy es una simulación académica, no autenticación real ni un control de seguridad de producción.
- Esta rama agrega validaciones de dominio, rechazo de IDs duplicados y transiciones de estado verificables para préstamos y devoluciones.

Consulta [README_LectMoCity.md](README_LectMoCity.md) para la descripción de funcionalidades y patrones.

## Estado
Proyecto académico en mantenimiento. Antes de considerarlo productivo, se requiere persistencia real, autenticación, pruebas automatizadas y validación integral.

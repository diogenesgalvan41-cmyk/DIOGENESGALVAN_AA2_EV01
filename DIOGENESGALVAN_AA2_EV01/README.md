# Proyecto: inventario
Plantilla para la evidencia GA7-220501096-AA2-EV01 (Diógenes Galván)

## Contenido
- Código fuente Java (Maven)
- Archivo de ejemplo de configuración: src/main/resources/application.properties.example
- Script SQL para crear la base de datos y la tabla: sql/schema.sql
- Instrucciones para ejecutar y empaquetar.

## Pasos para ejecutar (resumen)
1. Crear la base de datos ejecutando `sql/schema.sql` en MySQL (MySQL Workbench o consola).
2. Copiar `src/main/resources/application.properties.example` a `src/main/resources/application.properties`
   y cambiar `db.password` por la contraseña real de tu usuario MySQL.
3. En la raíz del proyecto ejecutar:
   ```
   mvn clean package
   mvn exec:java
   ```
4. Para empacar la evidencia: crear un ZIP con la carpeta `inventario` y añadir un archivo `repo_link.txt` con el enlace
   a tu repositorio Git.

## Notas
- No subas contraseñas reales al repositorio público.
- Ajusta nombres de paquetes y clases si tus artefactos anteriores usan otros nombres.

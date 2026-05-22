# proyecto2

Aplicación de consola para gestionar Brawlers y sincronizar datos externos usando Java, H2 y JSON.

## Descripción

Esta aplicación es una herramienta que proporciona una interfaz de línea de comandos para:

- listar brawlers persistidos en la base de datos local
- consultar datos de brawlers desde fuentes externas
- actualizar registros existentes con datos externos
- sincronizar datos parcial o completamente

El proyecto usa una base de datos H2 embebida y puede obtener datos externos desde archivos JSON locales o una API remota.

## Tecnologías

- **Lenguaje**: Java
- **Gestor de Dependencias**: Maven
- **Base de Datos**: H2 Database
- **ORM**: ORMLite
- **Mapeo de Objetos**: MapStruct
- **Serialización de JSON**: Jackson
- **Arquitectura**: Aplicación CLI modular basada en capas

## Estructura del Proyecto

- `src/main/java/com/agatem/proyecto2/`: código fuente principal
  - `controller/`: controlador de flujo de la aplicación
  - `external/`: DTO y proveedores externos de datos
  - `factory/`: fábrica de proveedores de datos externos
  - `mapper/`: conversiones entre DTO y entidades
  - `persistence/`: entidades de persistencia de brawlers
  - `service/`: lógica de negocio para brawlers
  - `view/`: vista de consola
- `src/main/resources/`: configuración de logs
- `data/`: datos persistentes de la aplicación
  - `brawlers/`: archivos JSON locales de brawlers
  - `database`: base de datos H2 generada
  - `logs/`: archivos de log de ejecución
- `download_brawlers.py`: script auxiliar para descargar datos de brawlers y guardarlos en `data/brawlers`

## Requisitos Previos

- Java JDK 21 o superior
- Maven 3.x
- Python 3 (opcional, para descargar archivos JSON locales)

## Configuración de datos locales

Si deseas usar datos JSON locales, ejecuta el script Python para descargar los archivos de brawlers:

```sh
python3 download_brawlers.py
```

Esto creará o actualizará el directorio `data/brawlers` con archivos JSON individuales por cada brawler.

## Compilar y ejecutar

1\. Compilar el proyecto:

```sh
mvn clean package
```

2\. Ejecutar la aplicación desde el JAR generado:

```sh
java -jar target/proyecto2-1.0-SNAPSHOT.jar
```

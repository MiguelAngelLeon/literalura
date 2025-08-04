<h1 align="center">📚 Literalura</h1> <p align="center"> <img src="https://raw.githubusercontent.com/MiguelAngelLeon/literalura/master/logo.png" alt="Literalura Logo" width="200"/> </p> <p align="center"> <img src="https://img.shields.io/badge/STATUS-En%20Desarrollo-green" alt="Status Badge" /> <img src="https://img.shields.io/github/languages/top/MiguelAngelLeon/literalura" alt="Top Language" /> <img src="https://img.shields.io/github/stars/MiguelAngelLeon/literalura?style=social" alt="GitHub stars" /> </p>
Índice
Descripción del Proyecto

Estado del Proyecto

Funcionalidades

Tecnologías Utilizadas

Acceso al Proyecto

Cómo Abrir y Ejecutar el Proyecto

Autores

Licencia

Descripción del Proyecto
Literalura es una aplicación de consola desarrollada en Java con Spring Boot y PostgreSQL que permite consultar, registrar y gestionar libros y autores utilizando datos proporcionados por la API pública Gutendex (https://gutendex.com/).

El proyecto facilita el manejo de una base de datos local con información relevante para usuarios interesados en literatura, bibliotecas digitales y gestión de libros, ofreciendo funcionalidades para buscar, filtrar y analizar datos sobre autores y libros.

Estado del Proyecto
🚧 Proyecto en desarrollo 🚧

Este repositorio está en constante evolución y mejoras. Se agradecen contribuciones y sugerencias.

Funcionalidades
Buscar libros por título y filtrarlos por idioma.

Consultar autores por su nombre y obtener autores vivos en un año específico.

Listar los libros y autores almacenados en la base de datos.

Identificar los 10 libros más populares según criterios internos.

Generar estadísticas y reportes basados en los datos de libros y autores.

Interfaz de consola intuitiva para ejecutar las consultas y operaciones.

Tecnologías Utilizadas
Java 17+

Spring Boot

Spring Data JPA

PostgreSQL (o base de datos SQL equivalente)

Maven para gestión de dependencias

Acceso al Proyecto
Puedes clonar este repositorio con el siguiente comando:

bash
git clone https://github.com/MiguelAngelLeon/literalura.git
Cómo Abrir y Ejecutar el Proyecto
Importa el proyecto en tu IDE favorito (IntelliJ IDEA, Eclipse, VSCode, etc.).

Configura la conexión a tu base de datos en src/main/resources/application.properties.

Instala las dependencias con Maven:

bash
mvn clean install
Ejecuta la aplicación:

bash
mvn spring-boot:run
Sigue las instrucciones en consola para usar las diferentes funcionalidades.

Autores
<img src="https://avatars.githubusercontent.com/u/72076250?v=4" width=115>
<sub>Miguel Angel Leon</sub>
Licencia
Este proyecto está bajo la licencia MIT. Consulta el archivo LICENSE para más detalles.

Si deseas soporte o más información, puedes abrir un issue en el repositorio o contactar al autor.

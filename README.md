OrgaSys — Sistema de Gestión Organizacional
1. Descripción
OrgaSys es una aplicación de escritorio desarrollada en Java para apoyar la gestión organizacional de una empresa. Permite administrar países, departamentos, cargos, empleados, proyectos y asignaciones de personal a proyectos. La información se almacena en una base de datos SQLite.

El proyecto aplica conceptos de Programación Orientada a Objetos (POO), separación de responsabilidades, validaciones y reglas de negocio. También incorpora consumo de servicios REST y procesamiento de JSON.

2. Tecnologías y dependencias
- Java: JDK 17 (el proyecto configura maven.compiler.release en 17).
- Gestor de dependencias y compilación: Maven.
- Interfaz gráfica: Java Swing.
- Base de datos: SQLite.
- Acceso a datos: JDBC mediante sqlite-jdbc 3.46.1.3.
- Procesamiento JSON: Jackson Databind 2.17.2.
- Pruebas: JUnit Jupiter 5.10.3.
- Servicios REST: REST Countries y JSONPlaceholder.
- IDE utilizado: Apache NetBeans.
Las dependencias se declaran en pom.xml y Maven las descarga al abrir o compilar el proyecto.

3. Funcionalidades
3.1 Gestión de países
- Consultar y administrar el catálogo de países.
- Importar información de países desde REST Countries.
- Utilizar los países disponibles en el formulario de empleados.
3.2 Gestión de departamentos
- Registrar, consultar, actualizar y eliminar departamentos.
- Definir el presupuesto de cada departamento.
- Validar el presupuesto y evitar la eliminación de departamentos que tengan empleados asociados.
3.3 Gestión de cargos
- Registrar, consultar, actualizar y eliminar cargos.
- Definir el salario base de cada cargo.
- Evitar la eliminación de cargos que tengan empleados asociados.
3.4 Gestión de empleados
- Registrar, consultar, actualizar y eliminar empleados.
- Asociar cada empleado con un país, departamento y cargo.
- Manejar tres tipos de empleado:
  - Permanente: salario base menos las deducciones de IHSS (3.5 %) y RAP (1.5 %).
  - Por hora: pago según tarifa y horas mensuales; las horas que exceden 160 se pagan al 150 %.
  - Por comisión: salario base más las ventas mensuales multiplicadas por el porcentaje de comisión.
- Validar el presupuesto departamental al registrar empleados.
3.5 Gestión de proyectos y asignaciones
- Registrar, consultar, actualizar y eliminar proyectos.
- Administrar las asignaciones de empleados a proyectos.
- Validar que un empleado no supere 40 horas semanales sumando sus asignaciones.
- Rechazar asignaciones duplicadas del mismo empleado al mismo proyecto.
- Permitir registrar un empleado con una primera asignación de proyecto opcional. Cuando se selecciona un proyecto, el registro del empleado y su primera asignación se procesan dentro de una misma transacción.
3.6 Planilla mensual
- Calcular el salario según el tipo concreto de empleado mediante el modelo orientado a objetos.
- Consultar y presentar resultados de planilla por departamento.
3.7 Integración REST
REST Countries

Se utiliza para consultar e importar información de países mediante solicitudes HTTP y procesamiento de respuestas JSON.

JSONPlaceholder

Se utiliza para demostrar operaciones HTTP:
- GET
- POST
- PUT
- DELETE
JSONPlaceholder es un servicio de prueba. Las operaciones de escritura devuelven respuestas simuladas y no persisten los cambios como lo haría una API de producción.

4. Reglas de negocio principales
- Los datos obligatorios deben validarse antes de guardar.
- El salario base y los presupuestos deben ser valores válidos y no negativos.
- La suma de las asignaciones de un empleado no puede superar 40 horas semanales.
- No se permite repetir la asignación de un empleado al mismo proyecto.
- No se deben eliminar departamentos, cargos o países que tengan empleados asociados.
- La suma de los salarios base de los empleados de un departamento no debe exceder el presupuesto departamental.
- El registro del empleado y su primera asignación, cuando se selecciona un proyecto, utiliza una transacción: si falla la asignación, se revierte también el registro del empleado.

5. Base de datos
La aplicación utiliza SQLite y el archivo de base de datos de ejecución se denomina:

orgasys.db

El esquema contiene las siguientes tablas:
- Pais
- Departamento
- Cargo
- Empleado
- Proyecto
- Asignacion

Las tablas utilizan claves primarias y foráneas, además de restricciones de integridad. La conexión de la aplicación activa PRAGMA foreign_keys.
Scripts SQL
En el proyecto se incluyen estos scripts en src/main/java/sql/:
- OrgaSys_Completo.sql: reúne la creación del esquema y la carga de datos de ejemplo.
- data.sql: contiene registros de ejemplo.
Antes de ejecutar un script manualmente, realiza una copia de seguridad de cualquier base de datos que quieras conservar y confirma que estás trabajando con una base de prueba. No ejecutes scripts de inicialización sobre una base con información importante sin revisar previamente su contenido.

6. Estructura del proyecto
El código fuente está organizado en paquetes Java dentro de src/main/java:
OrgaSys/
├── pom.xml
├── orgasys.db
└── src/
    ├── main/
    │   └── java/
    │       ├── app/
    │       ├── conexion/
    │       ├── controlador/
    │       ├── dao/
    │       ├── excepciones/
    │       ├── hn/uth/poo/orgasys/
    │       ├── integracion/
    │       ├── modelo/
    │       ├── servicio/
    │       ├── sql/
    │       └── vista/
    └── test/
        └── java/
            ├── dao/
            ├── integracion/
            ├── modelo/
            └── servicio/
Responsabilidades principales:
- modelo: entidades, jerarquía de empleados, interfaces y repositorios.
- dao: acceso a datos mediante JDBC.
- servicio: reglas y validaciones de negocio.
- controlador: comunicación entre las vistas y los servicios.
- vista: formularios y ventanas Swing.
- conexion: configuración y conexión SQLite.
- integracion: comunicación con servicios REST y procesamiento JSON.
- excepciones: excepciones propias de la aplicación.
- app: punto de entrada de la aplicación.

7. Requisitos previos
Antes de ejecutar el proyecto, instalar:
1. JDK 17.
2. Apache NetBeans (o un IDE compatible con proyectos Maven).
3. Maven, si se ejecutará desde una terminal y no se utilizará el Maven integrado del IDE.
Verifica la instalación de Java y Maven con:
java -version
mvn -version

8. Abrir y ejecutar en NetBeans
1. Descomprimir la carpeta del proyecto.
2. Abrir Apache NetBeans.
3. Seleccionar File → Open Project.
4. Elegir la carpeta raíz OrgaSys, donde se encuentra pom.xml.
5. Esperar a que Maven resuelva las dependencias.
6. Localizar la clase principal app.Main.
7. Ejecutar el proyecto desde NetBeans.
La aplicación utiliza SQLite para persistir la información. Comprueba la ubicación de orgasys.db al ejecutar desde el IDE para asegurarte de que estás utilizando la base de datos esperada.

9. Compilar y ejecutar pruebas
Desde una terminal, ubícate en la carpeta raíz del proyecto, donde está pom.xml.

Compilar y empaquetar:
mvn clean package
Ejecutar las pruebas:
mvn test
Resultado de pruebas registrado
En la ejecución documentada el 2 de diciembre de 2026 se obtuvo:
- Pruebas ejecutadas: 27.
- Fallos: 0.
- Errores: 0.
- Omitidas: 0.
- Resultado de Maven: BUILD SUCCESS.
Este resultado corresponde a esa ejecución; si se modifica el código, vuelve a ejecutar mvn test para confirmar el estado actual.

10. Integridad y seguridad de los datos
- Las operaciones JDBC utilizan sentencias preparadas (PreparedStatement) en los accesos revisados.
- Los recursos JDBC se gestionan con try-with-resources.
- La conexión SQLite activa las claves foráneas.
- Las operaciones que requieren atomicidad utilizan transacciones con commit y rollback.
- Para pruebas automatizadas de persistencia se utiliza una base SQLite temporal, separada de la base de datos de trabajo.

11. Repositorio y control de versiones
El proyecto incluye configuración de Git. Para consultar el estado y el historial desde la raíz del proyecto:
git status
git log --oneline

12. Integrantes
Grupo: #1
Glenis Lizeth Ulloa Ortega #251012161
Ailyn Encarnacion Bueso Ramírez #202610040261
Alexander Enmanuel Sauceda Palacios #202620060003
Lelis Armando Caballero Joaquin #202410150045
Fernando Josué Vargas Gonzales #202530110097
Franklyn Daniel Blanco Alcantara #202310010572
Asignatura: Programación Orientada a Objetos
Proyecto: OrgaSys — Sistema de Gestión Organizacional

13. Estado del proyecto
OrgaSys cuenta con módulos de gestión organizacional, persistencia SQLite, reglas de negocio, integración con servicios REST y pruebas automatizadas. La ejecución de pruebas documentada reportó 27 pruebas aprobadas.

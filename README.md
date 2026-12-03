# OrgaSys — Sistema de Gestión Organizacional

## Descripción

OrgaSys es una aplicación de escritorio desarrollada en Java para la gestión organizacional. Permite administrar empleados, departamentos, cargos, proyectos y asignaciones de empleados a proyectos, utilizando una base de datos SQLite para almacenar la información.

El sistema aplica principios de Programación Orientada a Objetos, separación de responsabilidades, validaciones y reglas de negocio.

## Integrantes del equipo

| Nombre completo | Número de cuenta |
|---|---|
| Glenis Lizeth Ulloa Ortega | 251012161 |
| Ailyn Encarnacion Bueso Ramírez | 202610040261 |
| Alexander Enmanuel Sauceda Palacios | 202620060003 |
| Lelis Armando Caballero Joaquin | 202410150045 |
| Fernando Josué Vargas Gonzales | 202530110097 |
| Franklyn Daniel Blanco Alcantara | 202310010572 |

## Información académica

- **Asignatura:** Programación Orientada a Objetos
- **Proyecto:** OrgaSys — Sistema de Gestión Organizacional
- **Repositorio:** https://github.com/glulloa/OrgaSys

## Tecnologías utilizadas

- Java
- Maven
- Java Swing
- SQLite
- JDBC
- JUnit 5
- REST APIs
- Jackson para procesamiento JSON

## Funcionalidades

### Gestión de empleados

- Registrar empleados.
- Consultar empleados.
- Actualizar empleados.
- Eliminar empleados.
- Manejo de empleados permanentes, por hora y por comisión.
- Cálculo de salarios según el tipo de empleado.
- Validación de presupuesto departamental.

### Gestión de departamentos

- Registrar departamentos.
- Consultar departamentos.
- Actualizar departamentos.
- Eliminar departamentos.
- Asignación y validación de presupuesto.
- Restricción para impedir la eliminación de departamentos con empleados asociados.

### Gestión de cargos

- Registrar cargos.
- Consultar cargos.
- Actualizar cargos.
- Eliminar cargos.
- Definición de salario base.
- Restricción para impedir la eliminación de cargos que tengan empleados asociados.

### Gestión de proyectos

- Registrar proyectos.
- Consultar proyectos.
- Actualizar proyectos.
- Eliminar proyectos.
- Manejo de presupuesto y fechas de proyecto.

### Gestión de asignaciones

- Asignar empleados a proyectos.
- Consultar asignaciones.
- Actualizar asignaciones.
- Eliminar asignaciones.
- Validación de máximo 40 horas semanales por empleado.
- Restricción de asignaciones duplicadas entre empleado y proyecto.

## Reglas de negocio

### Empleados permanentes

El salario neto se calcula aplicando las deducciones correspondientes:

- IHSS: 3.5%.
- RAP: 1.5%.

### Empleados por hora

- Se consideran hasta 160 horas mensuales como horas regulares.
- Las horas adicionales se pagan al 150% de la tarifa por hora.

### Empleados por comisión

El salario se calcula sumando el salario base más la comisión obtenida sobre las ventas mensuales.

### Asignaciones

- Un empleado no puede tener más de 40 horas semanales asignadas.
- No se permite registrar la misma asignación de empleado y proyecto más de una vez.

### Presupuesto departamental

El total de salarios de los empleados de un departamento no debe superar el presupuesto asignado al departamento.

## Base de datos

El sistema utiliza SQLite.

El archivo de base de datos se denomina:

`orgasys.db`

Las tablas principales son:

- Pais
- Departamento
- Cargo
- Empleado
- Proyecto
- Asignacion

Las relaciones entre las tablas se manejan mediante claves foráneas y restricciones de integridad.

## Integraciones REST

El proyecto incluye demostraciones de integración con servicios REST:

### REST Countries

Se utiliza para consultar información relacionada con países mediante solicitudes HTTP y procesamiento JSON. Los países importados se almacenan en SQLite.

URL utilizada:

https://restcountries.com/v3.1/region/americas?fields=name,cca2,capital

### JSONPlaceholder

Se utiliza para demostrar operaciones REST:

- GET
- POST
- PUT
- DELETE

URL utilizada:

https://jsonplaceholder.typicode.com/posts

**Importante:** JSONPlaceholder es un servicio de prueba. Las operaciones de escritura simulan respuestas y no representan almacenamiento permanente de información.

## Pruebas unitarias

El proyecto incorpora pruebas automatizadas utilizando JUnit 5 para verificar el funcionamiento de los módulos principales.

Se cuenta con un total de **27 pruebas unitarias**, orientadas a comprobar operaciones, reglas de negocio, validaciones y comportamiento de los componentes del sistema.

Para ejecutar las pruebas desde la terminal:

```bash
mvn clean test
```

## Estructura del proyecto

```text
OrgaSys
├── Source Packages
│   ├── app
│   ├── conexion
│   ├── controlador
│   ├── dao
│   ├── excepciones
│   ├── integracion
│   ├── modelo
│   ├── servicio
│   └── vista
├── Test Packages
├── Dependencies
├── sql
│   └── datos.sql
└── pom.xml
```

## Ejecución del proyecto

1. Abrir el proyecto OrgaSys en NetBeans.
2. Verificar que Maven descargue las dependencias necesarias.
3. Ejecutar la clase principal `app.Main`.
4. La aplicación abrirá la interfaz gráfica principal.
5. Desde el menú principal se puede acceder a los diferentes módulos de gestión.

## Datos de ejemplo

El proyecto incluye el archivo:

`sql/datos.sql`

Este script contiene registros de ejemplo para las tablas principales de la base de datos y está destinado a inicializar una base de datos de prueba.

**Importante:** antes de ejecutar el script, verificar que se esté utilizando una base de datos de prueba y que no contenga datos que se deseen conservar.

## Autoría

Grupo de trabajo de la asignatura Programación Orientada a Objetos.

## Estado del proyecto

Proyecto funcional con interfaz gráfica, persistencia SQLite, reglas de negocio, integraciones REST y pruebas automatizadas.

---

**OrgaSys — Sistema de Gestión Organizacional**  
Proyecto académico de Programación Orientada a Objetos.

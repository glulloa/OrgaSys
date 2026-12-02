# OrgaSys — Sistema de Gestión Organizacional

## Descripción

OrgaSys es una aplicación de escritorio desarrollada en Java para la gestión organizacional. Permite administrar empleados, departamentos, cargos, proyectos y asignaciones de empleados a proyectos, utilizando una base de datos SQLite para almacenar la información.

El sistema aplica principios de Programación Orientada a Objetos, separación de responsabilidades, validaciones y reglas de negocio.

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

Las relaciones entre las tablas se manejan mediante claves primarias, claves foráneas y restricciones de integridad.

## Integraciones REST

El proyecto incluye demostraciones de integración con servicios REST.

### REST Countries

Se utiliza para consultar información relacionada con países mediante solicitudes HTTP y procesamiento JSON.

### JSONPlaceholder

Se utiliza para demostrar operaciones REST:

- GET
- POST
- PUT
- DELETE

JSONPlaceholder es un servicio de demostración; las operaciones de escritura simulan respuestas y no representan persistencia real de datos.

## Pruebas

El proyecto incluye pruebas automatizadas con JUnit 5.

Resultado de la última ejecución confirmada:

- Pruebas ejecutadas: 23.
- Fallos: 0.
- Errores: 0.
- Omitidas: 0.
- Resultado de Maven: `BUILD SUCCESS`.

## Estructura del proyecto

```text
OrgaSys
├── Source Packages
│   ├── app
│   ├── conexion
│   ├── controlador
│   ├── dao
│   ├── excepciones
│   ├── hn.uth.poo.orgasys
│   ├── integracion
│   ├── modelo
│   ├── servicio
│   ├── sql
│   │   ├── OrgaSys_Completo.sql
│   │   └── data.sql
│   └── vista
├── Test Packages
├── Dependencies
├── Test Dependencies
├── Java Dependencies
└── Project Files
    └── pom.xml
```

## Ejecución del proyecto

1. Abrir Apache NetBeans.
2. Seleccionar **File → Open Project**.
3. Buscar y abrir la carpeta del proyecto OrgaSys.
4. Esperar a que Maven cargue las dependencias.
5. Ejecutar la clase principal `app.Main`.
6. La aplicación abrirá la interfaz gráfica principal.
7. Desde el menú principal se puede acceder a los diferentes módulos de gestión.

### Ejecución de pruebas

Las pruebas automatizadas pueden ejecutarse desde NetBeans seleccionando el proyecto y utilizando la opción **Test**.

También pueden ejecutarse desde una terminal ubicada en la raíz del proyecto mediante:

```bash
mvn test
```

## Scripts SQL y datos de ejemplo

El proyecto contiene los siguientes archivos SQL dentro del paquete `sql`:

- `OrgaSys_Completo.sql`: script que reúne la creación de las tablas y los datos de ejemplo.
- `data.sql`: contiene los registros de ejemplo para las tablas principales.

Estos archivos permiten preparar una base de datos de prueba.

**Importante:** antes de ejecutar cualquier script SQL, verificar que se esté utilizando una base de datos de prueba y que no contenga información que se desee conservar.

## Autor

Grupo #1 de la Clase Programación Orientada a Objetos.

## Estado del proyecto

Proyecto funcional con interfaz gráfica, persistencia SQLite, reglas de negocio, integraciones REST y pruebas automatizadas.

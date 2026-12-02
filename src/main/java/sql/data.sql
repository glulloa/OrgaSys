-- =========================================
-- DATOS DE EJEMPLO - ORGASYS
-- =========================================

-- PAÍSES
INSERT INTO Pais (id, codigo, nombre) VALUES
(1, 'HN', 'Honduras'),
(2, 'GT', 'Guatemala'),
(3, 'SV', 'El Salvador'),
(4, 'CR', 'Costa Rica');

-- DEPARTAMENTOS
INSERT INTO Departamento (id, nombre, presupuesto) VALUES
(1, 'Recursos Humanos', 150000),
(2, 'Tecnologia', 300000),
(3, 'Ventas', 250000),
(4, 'Administracion', 200000);

-- CARGOS
INSERT INTO Cargo (id, nombre, salarioBase) VALUES
(1, 'Gerente', 35000),
(2, 'Analista', 25000),
(3, 'Desarrollador', 30000),
(4, 'Asistente', 18000),
(5, 'Vendedor', 20000);

-- EMPLEADOS
-- PERMANENTES
INSERT INTO Empleado (
    id, nombre, apellido, identidad,
    paisId, departamentoId, cargoId,
    tipoEmpleado, salarioMensual,
    tarifaPorHora, horasMensuales,
    ventasMensuales, porcentajeComision
) VALUES
(1, 'Ana', 'Martinez', '0801199900011',
 1, 1, 1, 'PERMANENTE', 35000, 0, 0, 0, 0),

(2, 'Carlos', 'Lopez', '0801199900012',
 1, 2, 3, 'PERMANENTE', 30000, 0, 0, 0, 0),

(3, 'Maria', 'Hernandez', '0801199900013',
 2, 3, 5, 'PERMANENTE', 20000, 0, 0, 0, 0),

(4, 'Jose', 'Garcia', '0801199900014',
 1, 4, 4, 'PERMANENTE', 18000, 0, 0, 0, 0);

-- EMPLEADOS POR HORA
INSERT INTO Empleado (
    id, nombre, apellido, identidad,
    paisId, departamentoId, cargoId,
    tipoEmpleado, salarioMensual,
    tarifaPorHora, horasMensuales,
    ventasMensuales, porcentajeComision
) VALUES
(5, 'Luis', 'Perez', '0801199900015',
 1, 2, 2, 'POR_HORA', 0, 150, 160, 0, 0),

(6, 'Sofia', 'Rivera', '0801199900016',
 3, 4, 4, 'POR_HORA', 0, 120, 170, 0, 0);

-- EMPLEADOS POR COMISION
INSERT INTO Empleado (
    id, nombre, apellido, identidad,
    paisId, departamentoId, cargoId,
    tipoEmpleado, salarioMensual,
    tarifaPorHora, horasMensuales,
    ventasMensuales, porcentajeComision
) VALUES
(7, 'Pedro', 'Castillo', '0801199900017',
 1, 3, 5, 'POR_COMISION', 20000, 0, 0, 50000, 0.10),

(8, 'Laura', 'Mejia', '0801199900018',
 4, 3, 5, 'POR_COMISION', 20000, 0, 0, 80000, 0.08);

-- PROYECTOS
INSERT INTO Proyecto (
    id, nombre, presupuesto, fechaInicio, fechaFin
) VALUES
(1, 'Sistema de Recursos Humanos', 100000, '2026-01-01', '2026-06-30'),
(2, 'Plataforma Web Empresarial', 150000, '2026-02-01', '2026-08-30'),
(3, 'Campana de Ventas', 80000, '2026-03-01', '2026-05-30'),
(4, 'Modernizacion Administrativa', 90000, '2026-01-15', '2026-07-30');

-- ASIGNACIONES
INSERT INTO Asignacion (
    id, empleadoId, proyectoId, horasSemanales
) VALUES
(1, 1, 1, 10),
(2, 2, 2, 20),
(3, 3, 3, 15),
(4, 4, 4, 10),
(5, 5, 2, 20),
(6, 6, 4, 15),
(7, 7, 3, 25),
(8, 8, 3, 20);
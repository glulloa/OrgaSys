-- ============================================================
-- ORGASYS - SCRIPT SQL COMPLETO
-- Esquema de base de datos y datos iniciales de ejemplo
-- SQLite
--
-- Contenido:
--   1. Activación de claves foráneas
--   2. Creación de las seis tablas
--   3. Restricciones, claves primarias y foráneas
--   4. 33 registros de ejemplo
--
-- Nota: INSERT OR IGNORE permite volver a ejecutar este script
-- sin duplicar los registros de ejemplo que ya existan.
-- ============================================================

PRAGMA foreign_keys = ON;

BEGIN TRANSACTION;

-- ============================================================
-- 1. CREACIÓN DE TABLAS
-- ============================================================

CREATE TABLE IF NOT EXISTS Pais (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    codigo TEXT NOT NULL UNIQUE,
    nombre TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS Departamento (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL UNIQUE,
    presupuesto REAL NOT NULL CHECK (presupuesto >= 0)
);

CREATE TABLE IF NOT EXISTS Cargo (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    salarioBase REAL NOT NULL CHECK (salarioBase >= 0)
);

CREATE TABLE IF NOT EXISTS Empleado (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    apellido TEXT NOT NULL,
    identidad TEXT NOT NULL UNIQUE,
    paisId INTEGER NOT NULL,
    departamentoId INTEGER NOT NULL,
    cargoId INTEGER NOT NULL,
    tipoEmpleado TEXT NOT NULL,
    salarioMensual REAL DEFAULT 0,
    tarifaPorHora REAL DEFAULT 0,
    horasMensuales REAL DEFAULT 0,
    ventasMensuales REAL DEFAULT 0,
    porcentajeComision REAL DEFAULT 0,
    FOREIGN KEY (paisId) REFERENCES Pais(id),
    FOREIGN KEY (departamentoId) REFERENCES Departamento(id),
    FOREIGN KEY (cargoId) REFERENCES Cargo(id)
);

CREATE TABLE IF NOT EXISTS Proyecto (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    presupuesto REAL NOT NULL CHECK (presupuesto >= 0),
    fechaInicio TEXT,
    fechaFin TEXT
);

CREATE TABLE IF NOT EXISTS Asignacion (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    empleadoId INTEGER NOT NULL,
    proyectoId INTEGER NOT NULL,
    horasSemanales REAL NOT NULL CHECK (horasSemanales > 0),
    FOREIGN KEY (empleadoId) REFERENCES Empleado(id),
    FOREIGN KEY (proyectoId) REFERENCES Proyecto(id),
    UNIQUE (empleadoId, proyectoId)
);

-- ============================================================
-- 2. DATOS DE EJEMPLO: PAÍSES (4)
-- ============================================================

INSERT OR IGNORE INTO Pais (id, codigo, nombre) VALUES
(1, 'HN', 'Honduras'),
(2, 'GT', 'Guatemala'),
(3, 'SV', 'El Salvador'),
(4, 'CR', 'Costa Rica');

-- ============================================================
-- 3. DATOS DE EJEMPLO: DEPARTAMENTOS (4)
-- ============================================================

INSERT OR IGNORE INTO Departamento (id, nombre, presupuesto) VALUES
(1, 'Recursos Humanos', 150000),
(2, 'Tecnologia', 300000),
(3, 'Ventas', 250000),
(4, 'Administracion', 200000);

-- ============================================================
-- 4. DATOS DE EJEMPLO: CARGOS (5)
-- ============================================================

INSERT OR IGNORE INTO Cargo (id, nombre, salarioBase) VALUES
(1, 'Gerente', 35000),
(2, 'Analista', 25000),
(3, 'Desarrollador', 30000),
(4, 'Asistente', 18000),
(5, 'Vendedor', 20000);

-- ============================================================
-- 5. DATOS DE EJEMPLO: EMPLEADOS (8)
-- ============================================================

-- Empleados permanentes (4)
INSERT OR IGNORE INTO Empleado (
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

-- Empleados por hora (2)
INSERT OR IGNORE INTO Empleado (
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

-- Empleados por comisión (2)
INSERT OR IGNORE INTO Empleado (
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

-- ============================================================
-- 6. DATOS DE EJEMPLO: PROYECTOS (4)
-- ============================================================

INSERT OR IGNORE INTO Proyecto (
    id, nombre, presupuesto, fechaInicio, fechaFin
) VALUES
(1, 'Sistema de Recursos Humanos', 100000, '2026-01-01', '2026-06-30'),
(2, 'Plataforma Web Empresarial', 150000, '2026-02-01', '2026-08-30'),
(3, 'Campana de Ventas', 80000, '2026-03-01', '2026-05-30'),
(4, 'Modernizacion Administrativa', 90000, '2026-01-15', '2026-07-30');

-- ============================================================
-- 7. DATOS DE EJEMPLO: ASIGNACIONES (8)
-- ============================================================

INSERT OR IGNORE INTO Asignacion (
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

COMMIT;

-- ============================================================
-- 8. VERIFICACIONES
-- ============================================================

-- Debe devolver 1 si las claves foráneas están activadas.
PRAGMA foreign_keys;

-- No debe devolver filas si no existen referencias inválidas.
PRAGMA foreign_key_check;

-- Resumen de cantidad de registros por tabla.
SELECT 'Pais' AS tabla, COUNT(*) AS registros FROM Pais
UNION ALL
SELECT 'Departamento', COUNT(*) FROM Departamento
UNION ALL
SELECT 'Cargo', COUNT(*) FROM Cargo
UNION ALL
SELECT 'Empleado', COUNT(*) FROM Empleado
UNION ALL
SELECT 'Proyecto', COUNT(*) FROM Proyecto
UNION ALL
SELECT 'Asignacion', COUNT(*) FROM Asignacion;
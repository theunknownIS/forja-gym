-- 01_ddl.sql : estructura de la base de datos (DDL)
-- Orden: primero las tablas padre, después las hijas.
-- Estado: 'A' = activo, 'X' = eliminado (borrado lógico, no se pierde historial).
CREATE TABLE Rol (
    IdRol INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre TEXT NOT NULL,
    Estado TEXT NOT NULL DEFAULT 'A',
    FechaCreacion TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CONSTRAINT uqRolNombre UNIQUE (Nombre),
    CONSTRAINT ckRolEstado CHECK (Estado IN ('A', 'X'))
);
CREATE TABLE Usuario (
    IdUsuario INTEGER PRIMARY KEY AUTOINCREMENT,
    IdRol INTEGER NOT NULL,
    Usuario TEXT NOT NULL,
    Nombre TEXT NOT NULL,
    ClaveHash TEXT NOT NULL,
    ClaveSal TEXT NOT NULL,
    Estado TEXT NOT NULL DEFAULT 'A',
    FechaCreacion TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CONSTRAINT uqUsuarioUsuario UNIQUE (Usuario),
    CONSTRAINT ckUsuarioEstado CHECK (Estado IN ('A', 'X')),
    CONSTRAINT fkUsuarioRol FOREIGN KEY (IdRol) REFERENCES Rol (IdRol)
);
CREATE TABLE Socio (
    IdSocio INTEGER PRIMARY KEY AUTOINCREMENT,
    Cedula TEXT NOT NULL,
    Nombre TEXT NOT NULL,
    Apellido TEXT NOT NULL,
    Telefono TEXT,
    Correo TEXT,
    Estado TEXT NOT NULL DEFAULT 'A',
    FechaCreacion TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CONSTRAINT uqSocioCedula UNIQUE (Cedula),
    CONSTRAINT ckSocioCedula CHECK (length(Cedula) = 10),
    CONSTRAINT ckSocioEstado CHECK (Estado IN ('A', 'X'))
);
CREATE TABLE Plan (
    IdPlan INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre TEXT NOT NULL,
    DuracionDias INTEGER NOT NULL,
    Precio REAL NOT NULL,
    Estado TEXT NOT NULL DEFAULT 'A',
    FechaCreacion TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CONSTRAINT ckPlanDuracion CHECK (DuracionDias >= 1),
    CONSTRAINT ckPlanPrecio CHECK (Precio >= 0),
    CONSTRAINT ckPlanEstado CHECK (Estado IN ('A', 'X'))
);
CREATE TABLE Membresia (
    IdMembresia INTEGER PRIMARY KEY AUTOINCREMENT,
    IdSocio INTEGER NOT NULL,
    IdPlan INTEGER NOT NULL,
    FechaInicio TEXT NOT NULL,
    FechaFin TEXT NOT NULL,
    Estado TEXT NOT NULL DEFAULT 'A',
    FechaCreacion TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CONSTRAINT ckMembresiaFechas CHECK (FechaFin >= FechaInicio),
    CONSTRAINT ckMembresiaEstado CHECK (Estado IN ('A', 'X')),
    CONSTRAINT fkMembresiaSocio FOREIGN KEY (IdSocio) REFERENCES Socio (IdSocio),
    CONSTRAINT fkMembresiaPlan FOREIGN KEY (IdPlan) REFERENCES Plan (IdPlan)
);
CREATE TABLE Pago (
    IdPago INTEGER PRIMARY KEY AUTOINCREMENT,
    IdMembresia INTEGER NOT NULL,
    IdUsuario INTEGER,
    Monto REAL NOT NULL,
    Metodo TEXT NOT NULL,
    FechaPago TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CONSTRAINT ckPagoMonto CHECK (Monto >= 0),
    CONSTRAINT ckPagoMetodo CHECK (Metodo IN ('Efectivo', 'Transferencia', 'Tarjeta')),
    CONSTRAINT fkPagoMembresia FOREIGN KEY (IdMembresia) REFERENCES Membresia (IdMembresia),
    CONSTRAINT fkPagoUsuario FOREIGN KEY (IdUsuario) REFERENCES Usuario (IdUsuario)
);
CREATE TABLE Tarjeta (
    IdTarjeta INTEGER PRIMARY KEY AUTOINCREMENT,
    IdSocio INTEGER NOT NULL,
    Uid TEXT NOT NULL,
    Estado TEXT NOT NULL DEFAULT 'A',
    FechaCreacion TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CONSTRAINT ckTarjetaEstado CHECK (Estado IN ('A', 'X')),
    CONSTRAINT fkTarjetaSocio FOREIGN KEY (IdSocio) REFERENCES Socio (IdSocio)
);
CREATE TABLE Acceso (
    IdAcceso INTEGER PRIMARY KEY AUTOINCREMENT,
    IdSocio INTEGER,
    Uid TEXT NOT NULL,
    Permitido INTEGER NOT NULL,
    Motivo TEXT NOT NULL,
    FechaHora TEXT NOT NULL DEFAULT (datetime('now', 'localtime')),
    CONSTRAINT ckAccesoPermitido CHECK (Permitido IN (0, 1)),
    CONSTRAINT fkAccesoSocio FOREIGN KEY (IdSocio) REFERENCES Socio (IdSocio)
);
-- Únicos solo entre los activos: lo eliminado queda como historial y no estorba.
CREATE UNIQUE INDEX uxPlanNombre ON Plan (Nombre)
WHERE Estado = 'A';
CREATE UNIQUE INDEX uxTarjetaUid ON Tarjeta (Uid)
WHERE Estado = 'A';
CREATE UNIQUE INDEX uxTarjetaSocio ON Tarjeta (IdSocio)
WHERE Estado = 'A';
-- Índices para buscar rápido.
CREATE INDEX ixMembresiaSocio ON Membresia (IdSocio, FechaFin);
CREATE INDEX ixAccesoFecha ON Acceso (FechaHora);
-- Vista: cada socio con su última membresía y los días que le quedan.
CREATE VIEW vwSocioMembresia AS
SELECT s.IdSocio,
    s.Cedula,
    s.Nombre || ' ' || s.Apellido AS Socio,
    p.Nombre AS Plan,
    m.FechaInicio,
    m.FechaFin,
    CAST(
        julianday(m.FechaFin) - julianday(date('now', 'localtime')) AS INTEGER
    ) AS DiasRestantes
FROM Socio s
    LEFT JOIN Membresia m ON m.IdMembresia = (
        SELECT u.IdMembresia
        FROM Membresia u
        WHERE u.IdSocio = s.IdSocio
            AND u.Estado = 'A'
        ORDER BY u.FechaFin DESC
        LIMIT 1
    )
    LEFT JOIN Plan p ON p.IdPlan = m.IdPlan
WHERE s.Estado = 'A';
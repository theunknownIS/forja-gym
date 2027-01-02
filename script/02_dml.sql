-- 02_dml.sql : datos iniciales (DML). Los socios son inventados, solo para probar.

INSERT INTO Rol (Nombre) VALUES ('Administrador'), ('Recepcionista');

INSERT INTO Plan (Nombre, DuracionDias, Precio) VALUES
    ('Diario',       1,   3.00),
    ('Mensual',     30,  30.00),
    ('Trimestral',  90,  80.00),
    ('Anual',      365, 280.00);

INSERT INTO Socio (Cedula, Nombre, Apellido, Telefono) VALUES
    ('1700001017', 'Ana',    'Torres',  '0990000001'),
    ('1700002023', 'Bruno',  'Salas',   '0990000002'),
    ('1700003039', 'Carla',  'Vega',    '0990000003'),
    ('1700004045', 'Diego',  'Mora',    '0990000004');

-- Ana: vigente. Bruno: vence en 3 días. Carla: venció hace 5 días. Diego: sin membresía.
INSERT INTO Membresia (IdSocio, IdPlan, FechaInicio, FechaFin) VALUES
    (1, 3, date('now','localtime','-10 days'), date('now','localtime','+79 days')),
    (2, 2, date('now','localtime','-26 days'), date('now','localtime','+3 days')),
    (3, 2, date('now','localtime','-34 days'), date('now','localtime','-5 days'));

INSERT INTO Pago (IdMembresia, Monto, Metodo, FechaPago) VALUES
    (1, 80.00, 'Transferencia', datetime('now','localtime','-10 days')),
    (2, 30.00, 'Efectivo',      datetime('now','localtime','-26 days')),
    (3, 30.00, 'Efectivo',      datetime('now','localtime','-34 days'));

INSERT INTO Tarjeta (IdSocio, Uid, Estado) VALUES
    (1, '04A1B2C3', 'A'),
    (2, '04D4E5F6', 'A'),
    (3, '04778899', 'A'),
    (4, '04ABCDEF', 'X');
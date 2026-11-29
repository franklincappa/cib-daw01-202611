/* =========================================================
   Gestión de Clientes v2 - Datos iniciales
   Ejecutar DESPUÉS de 01_crear_base_y_tablas.sql
   ========================================================= */

USE GestionClientesDB;
GO

-- Tipos de documento (id 1..4)
INSERT INTO tipo_documento (codigo, descripcion) VALUES
(N'DNI', N'Documento Nacional de Identidad'),
(N'CE',  N'Carné de Extranjería'),
(N'PAS', N'Pasaporte'),
(N'RUC', N'Registro Único de Contribuyentes');
GO

-- Departamentos del Perú con su capital (id 1..25, en orden alfabético)
INSERT INTO departamento (nombre, capital) VALUES
(N'Amazonas',      N'Chachapoyas'),       -- 1
(N'Áncash',        N'Huaraz'),            -- 2
(N'Apurímac',      N'Abancay'),           -- 3
(N'Arequipa',      N'Arequipa'),          -- 4
(N'Ayacucho',      N'Ayacucho'),          -- 5
(N'Cajamarca',     N'Cajamarca'),         -- 6
(N'Callao',        N'Callao'),            -- 7
(N'Cusco',         N'Cusco'),             -- 8
(N'Huancavelica',  N'Huancavelica'),      -- 9
(N'Huánuco',       N'Huánuco'),           -- 10
(N'Ica',           N'Ica'),               -- 11
(N'Junín',         N'Huancayo'),          -- 12
(N'La Libertad',   N'Trujillo'),          -- 13
(N'Lambayeque',    N'Chiclayo'),          -- 14
(N'Lima',          N'Lima'),              -- 15
(N'Loreto',        N'Iquitos'),           -- 16
(N'Madre de Dios', N'Puerto Maldonado'),  -- 17
(N'Moquegua',      N'Moquegua'),          -- 18
(N'Pasco',         N'Cerro de Pasco'),    -- 19
(N'Piura',         N'Piura'),             -- 20
(N'Puno',          N'Puno'),              -- 21
(N'San Martín',    N'Moyobamba'),         -- 22
(N'Tacna',         N'Tacna'),             -- 23
(N'Tumbes',        N'Tumbes'),            -- 24
(N'Ucayali',       N'Pucallpa');          -- 25
GO

-- Clientes (id 1..8)
INSERT INTO cliente (id_tipo_documento, numero_documento, nombres, apellidos, email, telefono, direccion, id_departamento) VALUES
(1, N'45678912',    N'Ana',     N'Torres Ruiz',     N'ana.torres@gmail.com',   N'987654321', N'Av. Arequipa 1250, Lince',          15),
(1, N'41234567',    N'Luis',    N'Quispe Mamani',   N'lquispe@empresa.pe',     N'912345678', N'Jr. Lima 340',                      21),
(1, N'70112233',    N'María',   N'Flores Huamán',   N'maria.flores@gmail.com', N'956123789', N'Calle Mercaderes 210',              4),
(4, N'20601234567', N'Jorge',   N'Ramírez Díaz',    N'jramirez@empresa.pe',    N'944556677', N'Av. España 820',                    13),
(2, N'001234567',   N'Carla',   N'Méndez Rossi',    N'cmendez@outlook.com',    N'923456781', N'Av. El Sol 455',                    8),
(1, N'46789123',    N'Pedro',   N'Castillo Huanca', N'pcastillo@gmail.com',    N'967812345', N'Av. Grau 1020',                     20),
(3, N'PE1234567',   N'Sofía',   N'Paredes Soto',    N'sparedes@gmail.com',     NULL,         N'Av. Sáenz Peña 330',                7),
(1, N'72345610',    N'Miguel',  N'Rojas Chávez',    N'mrojas@empresa.pe',      N'981234560', N'Jr. Próspero 560',                  16);
GO

-- Contactos de clientes (varios por cliente; algunos clientes sin contactos)
INSERT INTO cliente_contacto (id_cliente, nombre_contacto, parentesco, telefono, email) VALUES
(1, N'Rosa Ruiz Paredes',     N'Madre',    N'999111222', N'rosa.ruiz@gmail.com'),
(1, N'Carlos Torres Ruiz',    N'Hermano',  N'999333444', NULL),
(2, N'Elena Mamani Ccori',    N'Esposa',   N'951222333', N'emamani@gmail.com'),
(3, N'Julio Flores Rivas',    N'Padre',    N'958777666', NULL),
(3, N'Lucía Huamán Ortiz',    N'Madre',    N'958777667', N'lhuaman@gmail.com'),
(3, N'Diego Flores Huamán',   N'Hermano',  NULL,         N'dflores@gmail.com'),
(4, N'Patricia Vega León',    N'Gerente',  N'944000111', N'pvega@empresa.pe'),
(5, N'Marco Rossi',           N'Esposo',   N'923000999', NULL),
(6, N'Teresa Huanca Lazo',    N'Madre',    N'967000123', NULL),
(8, N'Andrea Chávez Ríos',    N'Hermana',  N'981000456', N'achavez@gmail.com');
GO

-- Verificación rápida
SELECT c.id_cliente, td.codigo, c.numero_documento, c.apellidos, c.nombres,
       d.capital + N' / ' + d.nombre AS ciudad_departamento,
       (SELECT COUNT(*) FROM cliente_contacto cc WHERE cc.id_cliente = c.id_cliente) AS contactos
FROM cliente c
JOIN tipo_documento td ON td.id_tipo_documento = c.id_tipo_documento
JOIN departamento d    ON d.id_departamento    = c.id_departamento
ORDER BY c.apellidos;
GO

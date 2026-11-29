/* =========================================================
   Gestión de Clientes v2 - Script de creación
   Base de datos: GestionClientesDB (SQL Server 2019 / 2022)
   Ejecutar en SSMS o Azure Data Studio ANTES de iniciar la app
   ========================================================= */

IF DB_ID('GestionClientesDB') IS NULL
    CREATE DATABASE GestionClientesDB;
GO

USE GestionClientesDB;
GO

-- Borrar en orden inverso a las dependencias (primero las hijas)
DROP TABLE IF EXISTS cliente_contacto;
DROP TABLE IF EXISTS cliente;
DROP TABLE IF EXISTS departamento;
DROP TABLE IF EXISTS tipo_documento;
GO

-- 1) Catálogo: tipos de documento de identidad
CREATE TABLE tipo_documento (
    id_tipo_documento INT IDENTITY(1,1) NOT NULL,
    codigo            NVARCHAR(10)  NOT NULL,
    descripcion       NVARCHAR(60)  NOT NULL,
    CONSTRAINT PK_tipo_documento PRIMARY KEY (id_tipo_documento)
);
GO

-- 2) Catálogo: departamentos del Perú y su ciudad capital
CREATE TABLE departamento (
    id_departamento INT IDENTITY(1,1) NOT NULL,
    nombre          NVARCHAR(50)  NOT NULL,
    capital         NVARCHAR(50)  NOT NULL,
    CONSTRAINT PK_departamento PRIMARY KEY (id_departamento)
);
GO

-- 3) Tabla principal: clientes
CREATE TABLE cliente (
    id_cliente        INT IDENTITY(1,1) NOT NULL,
    id_tipo_documento INT           NOT NULL,
    numero_documento  NVARCHAR(15)  NOT NULL,
    nombres           NVARCHAR(60)  NOT NULL,
    apellidos         NVARCHAR(60)  NOT NULL,
    email             NVARCHAR(100) NULL,
    telefono          NVARCHAR(15)  NULL,
    direccion         NVARCHAR(150) NULL,
    id_departamento   INT           NOT NULL,
    fecha_registro    DATE          NOT NULL CONSTRAINT DF_cliente_fecha DEFAULT (CAST(GETDATE() AS DATE)),
    CONSTRAINT PK_cliente PRIMARY KEY (id_cliente),
    CONSTRAINT FK_cliente_tipo_documento FOREIGN KEY (id_tipo_documento)
        REFERENCES tipo_documento (id_tipo_documento),
    CONSTRAINT FK_cliente_departamento FOREIGN KEY (id_departamento)
        REFERENCES departamento (id_departamento)
);
GO

-- 4) Tabla dependiente: contactos de cada cliente (1 cliente -> N contactos)
CREATE TABLE cliente_contacto (
    id_contacto     INT IDENTITY(1,1) NOT NULL,
    id_cliente      INT           NOT NULL,
    nombre_contacto NVARCHAR(100) NOT NULL,
    parentesco      NVARCHAR(30)  NOT NULL,
    telefono        NVARCHAR(15)  NULL,
    email           NVARCHAR(100) NULL,
    CONSTRAINT PK_cliente_contacto PRIMARY KEY (id_contacto),
    CONSTRAINT FK_contacto_cliente FOREIGN KEY (id_cliente)
        REFERENCES cliente (id_cliente)
);
GO

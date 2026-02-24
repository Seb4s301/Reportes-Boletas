CREATE DATABASE IF NOT EXISTS sistema_boletas;
USE sistema_boletas;

-- Tabla cliente
CREATE TABLE cliente (
    DNI_Cliente VARCHAR(20) PRIMARY KEY,
    Nombre_Cliente VARCHAR(100)
);

-- Tabla empresa
CREATE TABLE empresa (
    RUC_Empresa VARCHAR(20) PRIMARY KEY,
    Nombre_Empresa VARCHAR(100),
    Direccion_Empresa VARCHAR(200)
    
);

-- Tabla producto
CREATE TABLE producto (
    Id_Producto INT AUTO_INCREMENT PRIMARY KEY,
    Nombre_Producto VARCHAR(100),
    Costo DECIMAL(10,2)
);

-- Tabla boleta
CREATE TABLE boleta (
	Nro_Boleta VARCHAR(20) ,
    Fecha DATE,
    DNI_Cliente VARCHAR(20),
    Importe_Total DECIMAL(10,2),
    RUC_Empresa VARCHAR(20),
    PRIMARY KEY (Nro_Boleta, RUC_Empresa),
    UNIQUE (Nro_Boleta),
    FOREIGN KEY (RUC_Empresa) REFERENCES empresa(RUC_Empresa),
    FOREIGN KEY (DNI_Cliente) REFERENCES cliente(DNI_Cliente)
);


-- Tabla detalle_boleta
CREATE TABLE detalle_boleta (
    Nro_Boleta VARCHAR(20),
    Id_Producto INT,
    Cantidad INT,
    Importe_Total DECIMAL(10,2),
    igv DECIMAL (10,2),
    PRIMARY KEY (Nro_Boleta, Id_Producto),
    FOREIGN KEY (Nro_Boleta) REFERENCES boleta(Nro_Boleta),
    FOREIGN KEY (Id_Producto) REFERENCES producto(Id_Producto)
);

-- Tabla reportes
CREATE TABLE vista_Reportes (
    Nro_Boleta VARCHAR(20) PRIMARY KEY,
    Cliente VARCHAR(100),
    Fecha DATE,
    Importe_Total DECIMAL(10,2)
);

INSERT INTO empresa (RUC_Empresa, Nombre_Empresa, Direccion_Empresa)
VALUES ('10442057163', 'PODOLOGIA NADIRA PERU', 'MZA. III LOTE. 13 Villa de Jesus - VES - Lima - Lima');

CREATE TABLE usuarios(
    id_usuario NUMBER(4,0) GENERATED ALWAYS AS IDENTITY,
    cedula VARCHAR2(10) NOT NULL,
    contrasenia NVARCHAR2(100) NOT NULL,
    nombre VARCHAR2(50) NOT NULL,
    apellido VARCHAR2(50) NOT NULL,
    rol NUMBER(2,0) NOT NULL,
    CONSTRAINT PK_ID_USUARIO PRIMARY KEY(id_usuario)
    
);


CREATE TABLE empleados(
	id_empleado NUMBER(5,0) GENERATED ALWAYS AS IDENTITY,
	nombre VARCHAR2(50) NOT NULL,
	apellido VARCHAR2(50) NOT NULL
	cargo VARCHAR2(30) NOT NULL,
	salario DECIMAL(12, 2) NULL,
	fecha_ingreso DATE NULL,
	usuario_creacion NUMBER(5,0) NULL,
	telefono VARCHAR2(20) NOT NULL
	direccion NVARCHAR2(100) NOT NULL
	coordenadas [varchar](100) NULL,
    CONSTRAINT PK_ID_EMPLEADO PRIMARY KEY(id_empleado)
);
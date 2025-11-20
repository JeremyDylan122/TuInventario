# 🛍️ TuShopInventario  
**Sistema de Gestión de Inventario – Java Swing + MySQL (Docker)**

TuShopInventario es una aplicación de escritorio desarrollada en **Java (JDK 8/11+)** con **Swing**, diseñada para gestionar los datos esenciales de una tienda: **Empleados**, **Insumos** y **Productos**.  
Implementa operaciones **CRUD completas**, arquitectura **MVC**, y conexión a una base de datos **MySQL remota alojada en Docker**.

---
🧑‍💻 Autores

**Jeremy Hanglin**
**Jonathan Rivera**
**Martin Caviedes**
---
## 📌 Características principales

### ✔️ Interfaz gráfica completa
- Menú principal intuitivo.  
- Formularios por módulo (Empleado, Insumo, Producto).  
- Tablas con datos dinámicos.  
- Actualización en tiempo real después de cada acción.  
- Soporte opcional para edición directa desde tabla.

### ✔️ CRUD Completo
Cada módulo cuenta con:
- Registrar  
- Buscar por ID  
- Actualizar  
- Eliminar con validación  
- Listar todos los registros

### ✔️ Conexión a MySQL en Docker
El sistema se conecta mediante JDBC a una base de datos MySQL corriendo dentro de un contenedor Docker (local o remoto).

### ✔️ Arquitectura MVC
- **Modelo:** POJOs (`Empleado`, `Insumo`, `Producto`)
- **Controlador:** `RegistroEmpleado`, `RegistroInsumo`, `RegistroProducto`
- **Vista:** Formularios Swing (`Form_*`)
- **BD:** Clase `Conexion` con manejo centralizado

---

# 🗄️ Estructura del Proyecto
```
TuShopInventario/
│
├── src/
│ ├── bd/
│ │ └── Conexion.java
│ ├── controlador/
│ │ ├── RegistroEmpleado.java
│ │ ├── RegistroProducto.java
│ │ └── RegistroInsumo.java
│ ├── modelo/
│ │ ├── Empleado.java
│ │ ├── Producto.java
│ │ └── Insumo.java
│ └── vista/
│ ├── Form_Menu_Principal.java
│ ├── Form_Empleado.java
│ ├── Form_Producto.java
│ └── Form_Insumo.java
│
└── dist/
└── TuShopInventario.jar
```
---
# 📂 Base de datos utilizada
### 🟦 Tabla: empleado

- id_empleado (PK)
- nombre_empleado
- cargo_empleado
- fecha_inicio_contrato

## 🟪 Tabla: insumo

- id_insumo (PK)
- id_insumo (PK)
- nombre_insumo
- cant_insumo
- costo_insumo
- id_empleado (NULL / FK opcional)

### 🟥 Tabla: producto

- id_producto (PK)
- nombre_producto
- cant_producto
- precio_producto
- estilo_producto
- disponible (TINYINT → boolean en Java)
- id_empleado (NULL / FK opcional)
---

# 🎯Funcionalidades por módulo

## 👨‍💼 Empleado
- Registro
- Eliminación con validación
- Actualización (incluye fecha con validación)
- Búsqueda por ID
- Tabla con recarga dinámica

## 📦 Insumo
- CRUD completo
- Búsqueda y actualización tipo formulario
- Eliminación segura
- Tabla editable opcional

## 👕 Producto
- CRUD completo
- Checkbox para disponibilidad
- Validación numérica
- Actualización inmediata en BD
- Tabla actualizada automáticamente
---
## 🌐 Conexión remota

La aplicación soporta conexiones a:
- Docker local
- Docker remoto
- Servidores MySQL en red interna
- Contenedores en la nube (AWS, Oracle Cloud, Azure, etc.)
Gracias al uso de JDBC y un método centralizado, cambiar la IP del servidor es muy simple.

# 🛒 Sistema de Ventas

Sistema de escritorio para la gestión de ventas de una empresa, desarrollado en **Java**, **Swing**, **MySQL** y **JasperReports**. Permite administrar clientes, empleados, productos, distritos y facturación, además de generar reportes en PDF.

> 🎓 Proyecto académico desarrollado con NetBeans IDE.

---

## ✨ Características

- 🔐 Autenticación de usuarios.
- 👥 Gestión de clientes.
- 👨‍💼 Gestión de empleados.
- 📦 Gestión de productos.
- 📍 Gestión de distritos.
- 🧾 Emisión de facturas.
- 📄 Reportes en PDF con JasperReports.
- 🕵️ Auditoría de facturas.
- 🖥️ Interfaz MDI (Multiple Document Interface).

---

## 🛠️ Tecnologías

| Tecnología | Descripción |
|------------|-------------|
| ☕ Java | Lógica de negocio |
| 🖼️ Swing / AWT | Interfaz gráfica |
| 🗄️ MySQL | Base de datos |
| 📑 JasperReports | Reportes PDF |
| 📅 JCalendar | Selector de fechas |
| 🔨 Apache Ant | Compilación |
| 💻 NetBeans IDE | Entorno de desarrollo |

---

## 📂 Estructura del proyecto

```text
VentasJhoel/
├── src/
│   ├── conexion/
│   ├── to/
│   ├── dao/
│   ├── interfaz/
│   ├── gui/
│   ├── reporte/
│   ├── iconos/
│   ├── Sexo/
│   └── libreria/
├── build.xml
├── manifest.mf
└── nbproject/
```

---

## 🏛️ Arquitectura

El proyecto está organizado en una arquitectura por capas:

- **TO (Transfer Object):** Modela las entidades del sistema (`ClienteTO`, `EmpleadoTO`, `FacturaTO`, etc.).
- **DAO (Data Access Object):** Implementa las operaciones CRUD de cada entidad mediante la interfaz `ventaInterface<T>`.
- **Conexión:** `conMySql` administra una única conexión a MySQL mediante el patrón **Singleton**.
- **GUI:** Formularios desarrollados con **Java Swing** utilizando el editor visual **Matisse** de NetBeans.

---

## 🚀 Instalación

1. Clonar el repositorio.
2. Crear la base de datos `ventasjhoel` en MySQL.
3. Importar el script SQL incluido en el proyecto.
4. Configurar las credenciales de conexión en `conMySql`.
5. Abrir el proyecto con NetBeans.
6. Compilar y ejecutar.

---

## ⚠️ Notas

- Proyecto desarrollado con fines académicos.
- Las credenciales de conexión se encuentran configuradas directamente en el código como parte del ejercicio de aprendizaje.
- No está preparado para un entorno de producción.

---

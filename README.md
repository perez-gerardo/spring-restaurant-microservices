# 🍽️ Sistema de Gestión de Restaurante - Sabor Gourmet

Sistema completo de gestión para restaurantes desarrollado con **Spring Boot** (backend) y **Astro + Flowbite** (frontend). Incluye arquitectura monolítica y microservicios.

## 📋 Descripción

Sistema integral para la administración de restaurantes que permite gestionar clientes, mesas, menú, pedidos, ventas, inventario y usuarios del sistema, todo con un control de acceso basado en roles que garantiza que cada empleado solo acceda a las funcionalidades correspondientes a su puesto.

### ✨ Características Principales

- 🔐 **Autenticación y Autorización** basada en roles (Admin, Mozo, Cocinero, Cajero)
- 👥 **Gestión de Clientes** - Registro y administración de información de clientes
- 🪑 **Gestión de Mesas** - Control de disponibilidad y estados de mesas
- 🍕 **Gestión de Menú** - CRUD completo de platos con categorías
- 📝 **Gestión de Pedidos** - Creación y seguimiento de pedidos
- 💰 **Gestión de Ventas** - Facturación y registro de transacciones
- 📦 **Gestión de Inventario** - Control de insumos y stock
- 👤 **Gestión de Usuarios** - Administración de empleados y permisos

## 🏗️ Arquitectura

El proyecto incluye **dos arquitecturas**:

### 1. Monolito (Principal)
- Backend: Spring Boot 3.5.8 + MySQL
- Frontend: Astro + Flowbite + TailwindCSS
- Puerto Backend: `8081`
- Puerto Frontend: `4321`

### 2. Microservicios
Arquitectura basada en microservicios con:
- **Discovery Service** (Eureka) - Puerto `8761`
- **API Gateway** (Spring Cloud Gateway) - Puerto `9090`
- **Auth Service** - Autenticación JWT - Puerto `8083`
- **Restaurant Service** - Lógica de negocio - Puerto `8084`

## 🛠️ Tecnologías

### Backend
- Java 17+
- Spring Boot 3.5.8
- Spring Data JPA
- Spring Security
- MySQL 9.1
- Maven
- JWT (para microservicios)

### Frontend
- Astro
- Flowbite (componentes UI)
- TailwindCSS
- TypeScript
- Node.js

## 📦 Estructura del Proyecto

```
restaurant-management-system/
├── src/                          # Código fuente del monolito
│   ├── main/
│   │   ├── java/
│   │   │   └── com/tecsup/restaurantmanagementsystem/
│   │   │       ├── config/       # Configuraciones (Security, CORS)
│   │   │       ├── controller/   # Controladores REST
│   │   │       ├── model/        # Entidades JPA
│   │   │       ├── repository/   # Repositorios
│   │   │       └── service/      # Lógica de negocio
│   │   └── resources/
│   │       └── application.properties
├── frontend-flowbite/            # Frontend Astro
│   ├── src/
│   │   ├── pages/               # Páginas de la aplicación
│   │   ├── components/          # Componentes reutilizables
│   │   └── lib/                 # Utilidades y API client
│   └── package.json
├── microservices/               # Arquitectura de microservicios
│   ├── discovery-service/       # Eureka Server
│   ├── api-gateway/             # Spring Cloud Gateway
│   ├── auth-service/            # Servicio de autenticación
│   └── restaurant-service/      # Servicio de restaurante
└── pom.xml                      # Maven principal
```

## 🚀 Instalación y Ejecución

### Prerrequisitos
- Java 17 o superior
- Maven 3.6+
- MySQL 9.1
- Node.js 18+ y npm

### 1. Configurar Base de Datos

```sql
CREATE DATABASE restaurant_db;
```

Actualiza las credenciales en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/restaurant_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

### 2. Ejecutar Backend (Monolito)

```bash
# Compilar y ejecutar
mvn clean install
mvn spring-boot:run
```

El backend estará disponible en: `http://localhost:8081`

### 3. Ejecutar Frontend

```bash
cd frontend-flowbite
npm install
npm run dev
```

El frontend estará disponible en: `http://localhost:4321`

### 4. Ejecutar Microservicios (Opcional)

Orden de ejecución:

```bash
# 1. Discovery Service
cd microservices/discovery-service
mvn spring-boot:run

# 2. API Gateway
cd microservices/api-gateway
mvn spring-boot:run

# 3. Auth Service
cd microservices/auth-service
mvn spring-boot:run

# 4. Restaurant Service
cd microservices/restaurant-service
mvn spring-boot:run
```

## 👤 Credenciales de Acceso

| Usuario | Contraseña | Rol | Permisos |
|---------|-----------|-----|----------|
| admin | admin123 | ADMIN | Acceso completo |
| mozo | mozo123 | MOZO | Crear y gestionar pedidos |
| cocinero | cocinero123 | COCINERO | Ver y confirmar pedidos |
| cajero | cajero123 | CAJERO | Gestionar ventas y facturas |

## 📱 Funcionalidades por Rol

### 👨‍💼 Administrador
- Gestión completa de usuarios
- Configuración del sistema
- Reportes y estadísticas
- Gestión de inventario
- Gestión de menú

### 🧑‍🍳 Mozo
- Crear pedidos
- Asignar mesas
- Ver estado de pedidos
- Gestionar clientes

### 👨‍🍳 Cocinero
- Ver pedidos pendientes
- Marcar pedidos como preparados
- Ver detalles de platos

### 💵 Cajero
- Generar facturas
- Procesar pagos
- Ver historial de ventas

## 🔗 Endpoints Principales

### Monolito
- `GET /api/dashboard/stats` - Estadísticas del dashboard
- `GET /api/clientes` - Listar clientes
- `GET /api/mesas` - Listar mesas
- `GET /api/platos` - Listar platos
- `GET /api/pedidos` - Listar pedidos
- `GET /api/facturas` - Listar facturas
- `GET /api/insumos` - Listar insumos

### Microservicios
- `http://localhost:8761` - Eureka Dashboard
- `http://localhost:9090/api/auth/login` - Login (Auth Service)
- `http://localhost:9090/api/restaurant/platos` - Platos (Restaurant Service)

## 🤝 Contribuciones

Este proyecto fue desarrollado como parte de un proyecto académico en TECSUP.

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

## 👨‍💻 Autor

**Gerardo Pérez**
- GitHub: [@perez-gerardo](https://github.com/perez-gerardo)

---

⭐ Si este proyecto te fue útil, no olvides darle una estrella en GitHub!

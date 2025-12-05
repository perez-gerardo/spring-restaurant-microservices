# 📦 Inventory Service - Microservicio de Inventario

Microservicio independiente para la gestión de inventario del sistema de restaurante.

## 🎯 Propósito

Este microservicio maneja toda la lógica relacionada con:
- ✅ Gestión de insumos (CRUD completo)
- ✅ Control de stock
- ✅ Alertas de stock bajo
- ✅ Búsqueda de insumos
- ✅ Actualización de stock

## 🚀 Cómo Ejecutar

### Opción 1: Desde IntelliJ IDEA

1. Abre el proyecto en IntelliJ IDEA
2. Navega a: `microservices/inventory-service/src/main/java/com/tecsup/inventoryservice/`
3. Click derecho en `InventoryServiceApplication.java`
4. Selecciona `Run 'InventoryServiceApplication'`
5. Espera a que inicie (verás "Started InventoryServiceApplication")

### Opción 2: Desde Terminal

```bash
cd microservices/inventory-service
mvn spring-boot:run
```

## 🔧 Configuración

- **Puerto**: 8083
- **Base de Datos**: `restaurant_db` (misma que el backend principal)
- **URL Base**: `http://localhost:8083/api/inventory`

## 📡 Endpoints Disponibles

### Insumos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/inventory/insumos` | Obtener todos los insumos |
| GET | `/api/inventory/insumos/{id}` | Obtener insumo por ID |
| GET | `/api/inventory/insumos/stock-bajo` | Obtener insumos con stock bajo |
| GET | `/api/inventory/insumos/buscar?nombre=...` | Buscar insumos por nombre |
| GET | `/api/inventory/insumos/estado/{estado}` | Obtener insumos por estado |
| POST | `/api/inventory/insumos` | Crear nuevo insumo |
| PUT | `/api/inventory/insumos/{id}` | Actualizar insumo |
| PATCH | `/api/inventory/insumos/{id}/stock` | Actualizar stock (sumar/restar) |
| DELETE | `/api/inventory/insumos/{id}` | Eliminar insumo |

### Salud del Servicio

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/inventory/health` | Verificar estado del servicio |

## 🧪 Ejemplos de Uso

### Obtener todos los insumos
```bash
GET http://localhost:8083/api/inventory/insumos
```

### Obtener insumos con stock bajo
```bash
GET http://localhost:8083/api/inventory/insumos/stock-bajo
```

### Crear un nuevo insumo
```bash
POST http://localhost:8083/api/inventory/insumos
Content-Type: application/json

{
  "nombre": "Pollo",
  "unidadMedida": "kg",
  "stock": 50,
  "stockMinimo": 10,
  "precioCompra": 15.50,
  "estado": "activo"
}
```

### Actualizar stock (sumar 10 unidades)
```bash
PATCH http://localhost:8083/api/inventory/insumos/1/stock
Content-Type: application/json

{
  "cantidad": 10
}
```

### Actualizar stock (restar 5 unidades)
```bash
PATCH http://localhost:8083/api/inventory/insumos/1/stock
Content-Type: application/json

{
  "cantidad": -5
}
```

## 🔗 Integración con el Frontend

El frontend puede usar este microservicio directamente o a través del backend principal.

### Opción 1: Usar directamente desde el frontend

Actualiza `frontend-flowbite/src/lib/api.ts`:

```typescript
export const INVENTORY_API_URL = 'http://localhost:8083/api/inventory';

export async function fetchInsumos() {
  try {
    const response = await fetch(`${INVENTORY_API_URL}/insumos`, {
      credentials: 'include'
    });
    if (response.ok) {
      return await response.json();
    }
  } catch (error) {
    console.error('Error fetching insumos:', error);
  }
  return [];
}
```

### Opción 2: Usar a través del backend principal

El backend principal puede hacer llamadas HTTP al microservicio cuando sea necesario.

## 📝 Notas Importantes

1. **Base de Datos Compartida**: Este microservicio usa la misma base de datos que el backend principal (`restaurant_db`)
2. **CORS Configurado**: Permite peticiones desde `http://localhost:4321`
3. **Sin Eureka**: Este microservicio es independiente, no requiere servicio de descubrimiento
4. **Puerto 8083**: Asegúrate de que este puerto esté libre

## 🐛 Troubleshooting

### Error: "Port 8083 already in use"
- Verifica que no haya otra aplicación usando el puerto 8083
- Cambia el puerto en `application.properties` si es necesario

### Error: "Cannot connect to MySQL"
- Verifica que MySQL esté corriendo
- Verifica las credenciales en `application.properties`
- Asegúrate de que la base de datos `restaurant_db` exista

### Error: "Table 'insumo' doesn't exist"
- Asegúrate de que el backend principal haya creado las tablas primero
- O cambia `spring.jpa.hibernate.ddl-auto=none` a `update` temporalmente

## 📚 Tecnologías

- Spring Boot 3.5.8
- Spring Data JPA
- MySQL
- Maven


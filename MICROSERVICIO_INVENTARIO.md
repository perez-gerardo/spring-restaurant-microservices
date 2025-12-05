# 📦 Microservicio de Inventario - Guía de Implementación

## ✅ ¿Qué se ha creado?

Se ha implementado un **microservicio de inventario** completo e independiente que maneja toda la lógica relacionada con la gestión de insumos.

## 📁 Estructura Creada

```
microservices/
└── inventory-service/
    ├── pom.xml
    ├── README.md
    └── src/
        └── main/
            ├── java/
            │   └── com/tecsup/inventoryservice/
            │       ├── InventoryServiceApplication.java
            │       ├── config/
            │       │   └── CorsConfig.java
            │       ├── controller/
            │       │   └── InsumoController.java
            │       ├── model/
            │       │   └── Insumo.java
            │       ├── repository/
            │       │   └── InsumoRepository.java
            │       └── service/
            │           └── InsumoService.java
            └── resources/
                └── application.properties
```

## 🎯 Características del Microservicio

### ✅ Funcionalidades Implementadas

1. **CRUD Completo de Insumos**
   - Crear insumos
   - Leer insumos (todos, por ID, por estado)
   - Actualizar insumos
   - Eliminar insumos

2. **Gestión de Stock**
   - Obtener insumos con stock bajo
   - Actualizar stock (sumar/restar)
   - Búsqueda de insumos por nombre

3. **Configuración**
   - CORS configurado para frontend
   - Puerto independiente (8083)
   - Misma base de datos que el backend principal

## 🚀 Cómo Ejecutar el Microservicio

### Paso 1: Compilar el Proyecto

```bash
cd microservices/inventory-service
mvn clean install
```

### Paso 2: Ejecutar el Microservicio

**Opción A: Desde IntelliJ IDEA**
1. Abre el proyecto en IntelliJ
2. Navega a: `microservices/inventory-service/src/main/java/com/tecsup/inventoryservice/`
3. Click derecho en `InventoryServiceApplication.java`
4. Selecciona `Run 'InventoryServiceApplication'`

**Opción B: Desde Terminal**
```bash
cd microservices/inventory-service
mvn spring-boot:run
```

### Paso 3: Verificar que Funciona

Abre en el navegador:
- **Health Check**: http://localhost:8083/api/inventory/health
- **Todos los insumos**: http://localhost:8083/api/inventory/insumos

Deberías ver respuestas JSON.

## 🔗 Integración con el Frontend

El frontend ya está configurado para usar el microservicio. Los cambios realizados:

1. **`frontend-flowbite/src/lib/api.ts`**
   - Agregada constante `INVENTORY_API_URL`
   - Función `fetchInsumos()` actualizada para usar el microservicio
   - Incluye fallback al backend principal si el microservicio no está disponible

2. **`frontend-flowbite/src/pages/crud/inventario.astro`**
   - Actualizado para usar el microservicio para obtener insumos con stock bajo

3. **`frontend-flowbite/src/pages/crud/inventario/nuevo.astro`**
   - Actualizado para crear insumos a través del microservicio

## 📡 Endpoints del Microservicio

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/inventory/insumos` | Todos los insumos |
| GET | `/api/inventory/insumos/{id}` | Insumo por ID |
| GET | `/api/inventory/insumos/stock-bajo` | Insumos con stock bajo |
| GET | `/api/inventory/insumos/buscar?nombre=...` | Buscar por nombre |
| GET | `/api/inventory/insumos/estado/{estado}` | Insumos por estado |
| POST | `/api/inventory/insumos` | Crear insumo |
| PUT | `/api/inventory/insumos/{id}` | Actualizar insumo |
| PATCH | `/api/inventory/insumos/{id}/stock` | Actualizar stock |
| DELETE | `/api/inventory/insumos/{id}` | Eliminar insumo |
| GET | `/api/inventory/health` | Estado del servicio |

## 🧪 Probar el Microservicio

### 1. Verificar que está corriendo
```bash
curl http://localhost:8083/api/inventory/health
```

Respuesta esperada:
```json
{
  "status": "UP",
  "service": "inventory-service"
}
```

### 2. Obtener todos los insumos
```bash
curl http://localhost:8083/api/inventory/insumos
```

### 3. Crear un insumo
```bash
curl -X POST http://localhost:8083/api/inventory/insumos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Pollo",
    "unidadMedida": "kg",
    "stock": 50,
    "stockMinimo": 10,
    "precioCompra": 15.50,
    "estado": "activo"
  }'
```

## 🔧 Configuración

### Puerto
- **Microservicio**: 8083
- **Backend Principal**: 8081
- **Frontend**: 4321

### Base de Datos
- **Misma base de datos**: `restaurant_db`
- **Misma tabla**: `insumo`
- **Sin conflictos**: El microservicio solo lee/escribe en la tabla de insumos

## 💡 Ventajas de este Microservicio

1. **Independiente**: Puede ejecutarse por separado
2. **Escalable**: Puede escalarse independientemente
3. **Mantenible**: Lógica de inventario separada
4. **Testeable**: Fácil de probar de forma aislada
5. **Simple**: No requiere Eureka ni API Gateway

## 🎓 Para el Examen

Este microservicio demuestra:
- ✅ Separación de responsabilidades
- ✅ Arquitectura de microservicios
- ✅ REST API independiente
- ✅ Integración con frontend
- ✅ Uso de Spring Boot
- ✅ Configuración de CORS
- ✅ Gestión de base de datos compartida

## 📝 Notas Importantes

1. **Orden de Inicio**:
   - Primero: Backend principal (puerto 8081) - para crear las tablas
   - Segundo: Microservicio (puerto 8083)
   - Tercero: Frontend (puerto 4321)

2. **Base de Datos**:
   - El backend principal debe crear las tablas primero
   - El microservicio usa `ddl-auto=none` para no modificar el esquema

3. **CORS**:
   - Configurado para permitir `http://localhost:4321`
   - Permite credenciales (cookies)

## 🐛 Solución de Problemas

### Error: "Port 8083 already in use"
- Cambia el puerto en `application.properties`:
  ```properties
  server.port=8084
  ```

### Error: "Table 'insumo' doesn't exist"
- Asegúrate de que el backend principal haya creado las tablas
- O cambia temporalmente `ddl-auto=none` a `ddl-auto=update`

### El frontend no se conecta
- Verifica que el microservicio esté corriendo
- Revisa la consola del navegador (F12)
- Verifica que CORS esté configurado correctamente

## ✅ Checklist de Implementación

- [x] Estructura del microservicio creada
- [x] Modelo Insumo implementado
- [x] Repository implementado
- [x] Service implementado
- [x] Controller REST implementado
- [x] CORS configurado
- [x] application.properties configurado
- [x] Frontend actualizado para usar el microservicio
- [x] Documentación creada

## 🚀 Siguiente Paso

1. **Ejecuta el microservicio** siguiendo los pasos arriba
2. **Prueba los endpoints** con curl o Postman
3. **Verifica en el frontend** que funcione correctamente
4. **¡Listo para el examen!** 🎉


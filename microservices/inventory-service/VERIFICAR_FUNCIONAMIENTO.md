# ✅ Verificar que el Microservicio Funciona

## 🔍 Paso 1: Verificar en los Logs

En la consola de IntelliJ, busca esta línea:
```
Tomcat started on port 8083 (http) with context path '/'
```

Si ves **8083**, ¡está correcto! ✅

## 🌐 Paso 2: Probar en el Navegador

Abre tu navegador y prueba estos endpoints:

### 1. Health Check (Estado del Servicio)
**URL:** http://localhost:8083/api/inventory/health

**Deberías ver:**
```json
{
  "status": "UP",
  "service": "inventory-service"
}
```

### 2. Todos los Insumos
**URL:** http://localhost:8083/api/inventory/insumos

**Deberías ver:** Un array JSON con los insumos (puede estar vacío si no hay datos)

### 3. Insumos con Stock Bajo
**URL:** http://localhost:8083/api/inventory/insumos/stock-bajo

**Deberías ver:** Un array JSON con insumos que tienen stock bajo

## 🎨 Paso 3: Probar desde el Frontend

1. **Asegúrate de que el backend principal esté corriendo** (puerto 8081)

2. **Abre el frontend:**
   ```bash
   cd frontend-flowbite
   npm run dev
   ```

3. **Ve a la página de inventario:**
   - URL: http://localhost:4321/crud/inventario
   - Deberías ver la lista de insumos

4. **Prueba crear un insumo:**
   - Click en "Nuevo Insumo"
   - Llena el formulario
   - Click en "Guardar Insumo"
   - Debería funcionar sin errores

## ✅ Checklist de Verificación

- [ ] Logs muestran "port 8083"
- [ ] Health check funciona: http://localhost:8083/api/inventory/health
- [ ] Endpoint de insumos funciona: http://localhost:8083/api/inventory/insumos
- [ ] Frontend puede ver los insumos
- [ ] Puedes crear un insumo desde el frontend

## 🎉 ¡Si Todo Funciona!

¡Felicidades! Tu microservicio está funcionando correctamente y el frontend puede conectarse a él.

## 🐛 Si Hay Problemas

### Error: "Cannot GET /api/inventory/health"
- Verifica que el microservicio esté corriendo
- Verifica que esté en el puerto 8083

### Error: "Error al conectar con el servidor" en el frontend
- Verifica que el microservicio esté corriendo
- Abre la consola del navegador (F12) y revisa los errores
- Verifica que CORS esté configurado correctamente

### No aparecen insumos
- Verifica que el backend principal haya creado las tablas
- Verifica que haya datos en la base de datos


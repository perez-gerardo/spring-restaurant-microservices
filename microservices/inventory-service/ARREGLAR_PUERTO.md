# 🔧 Arreglar el Puerto del Microservicio

## ⚠️ Problema Detectado

El microservicio se está ejecutando en el puerto **8081** (puerto del backend principal) en lugar del puerto **8083** (puerto del microservicio).

## ✅ Solución: Configurar IntelliJ Correctamente

### Opción 1: Crear una Configuración de Ejecución Específica (RECOMENDADO)

1. **En IntelliJ IDEA, ve a la parte superior derecha** donde dice "InventoryServiceApplication" (al lado del botón de ejecutar)

2. **Click en la flecha hacia abajo** → **Edit Configurations...**

3. **En la ventana que se abre:**
   - Busca "InventoryServiceApplication" en la lista
   - Si no existe, click en el **+** (arriba a la izquierda) → **Application**

4. **Configura lo siguiente:**
   - **Name**: `InventoryServiceApplication`
   - **Main class**: `com.tecsup.inventoryservice.InventoryServiceApplication`
   - **Working directory**: `$PROJECT_DIR$/microservices/inventory-service`
   - **Use classpath of module**: Selecciona `inventory-service` (si aparece)
   - **JRE**: Java 17 o superior

5. **En "VM options"**, agrega:
   ```
   -Dspring.config.location=classpath:/application.properties
   ```

6. **En "Program arguments"**, agrega:
   ```
   --server.port=8083
   ```

7. **Click "OK"**

8. **Ejecuta de nuevo** con esta configuración

### Opción 2: Usar Variables de Entorno

1. **Edit Configurations...** (como arriba)

2. **En "Environment variables"**, agrega:
   ```
   SERVER_PORT=8083
   ```

3. **Click "OK" y ejecuta**

### Opción 3: Modificar application.properties Temporalmente

Si las opciones anteriores no funcionan, puedes forzar el puerto directamente en el código:

1. Abre: `microservices/inventory-service/src/main/resources/application.properties`

2. Asegúrate de que tenga:
   ```properties
   server.port=8083
   ```

3. **IMPORTANTE**: También verifica que IntelliJ esté leyendo este archivo y no el del proyecto principal.

## 🔍 Verificar que Funciona

Después de aplicar la solución, deberías ver en los logs:

```
Tomcat started on port 8083 (http) with context path '/'
```

Y NO:
```
Tomcat started on port 8081 (http) with context path '/'
```

## 🧪 Probar

Una vez que veas "port 8083", prueba:
- http://localhost:8083/api/inventory/health

Deberías ver:
```json
{
  "status": "UP",
  "service": "inventory-service"
}
```

## 📝 Nota Importante

El problema es que IntelliJ está usando el `classpath` del proyecto principal (`restaurant-management-system`) en lugar del classpath del microservicio (`inventory-service`). Por eso está leyendo el `application.properties` del proyecto principal (puerto 8081) en lugar del del microservicio (puerto 8083).


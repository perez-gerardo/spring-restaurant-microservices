# 🔧 Solución: El Microservicio está en Puerto 8081 en lugar de 8083

## ⚠️ Problema Detectado

En los logs veo:
```
Tomcat started on port 8081 (http) with context path '/'
```

Pero debería ser:
```
Tomcat started on port 8083 (http) with context path '/'
```

## ✅ Solución Rápida: Agregar Argumento de Línea de Comandos

### Paso 1: Detener el Microservicio
- Click en el botón **Stop** (cuadrado rojo) en IntelliJ

### Paso 2: Editar la Configuración de Ejecución

1. **En la parte superior derecha de IntelliJ**, donde dice "InventoryServiceApplication", haz click en la **flecha hacia abajo** (▼)

2. Selecciona **"Edit Configurations..."**

3. En la ventana que se abre, busca **"InventoryServiceApplication"** en la lista de la izquierda

4. En el panel derecho, busca la sección **"Program arguments"** o **"VM options"**

5. En **"Program arguments"**, agrega:
   ```
   --server.port=8083
   ```

6. **IMPORTANTE**: También verifica que:
   - **Working directory**: Sea `$PROJECT_DIR$/microservices/inventory-service`
   - O simplemente deja que IntelliJ lo detecte automáticamente

7. Click **"OK"**

### Paso 3: Ejecutar de Nuevo

1. Click en el botón **Run** (▶️) verde
2. Espera a que inicie
3. **Verifica en los logs** que ahora diga:
   ```
   Tomcat started on port 8083 (http) with context path '/'
   ```

## 🧪 Verificar que Funciona

Una vez que veas "port 8083", abre en tu navegador:

**http://localhost:8083/api/inventory/health**

Deberías ver:
```json
{
  "status": "UP",
  "service": "inventory-service"
}
```

## 📝 Explicación

El problema es que IntelliJ está leyendo el `application.properties` del proyecto principal (que tiene `server.port=8081`) en lugar del `application.properties` del microservicio (que tiene `server.port=8083`).

Al agregar `--server.port=8083` en los argumentos del programa, Spring Boot usará ese puerto sin importar qué diga el archivo de propiedades.

## ✅ Checklist

- [ ] Microservicio detenido
- [ ] Configuración editada con `--server.port=8083`
- [ ] Microservicio ejecutado de nuevo
- [ ] Logs muestran "port 8083"
- [ ] Health check funciona: http://localhost:8083/api/inventory/health

## 🎉 ¡Listo!

Una vez que funcione en el puerto 8083, el frontend podrá conectarse correctamente al microservicio.


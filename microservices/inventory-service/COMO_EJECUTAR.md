# 🚀 Cómo Ejecutar el Microservicio de Inventario

## ⚠️ Problema: Maven no está en el PATH

Si ves el error `mvn : El término 'mvn' no se reconoce`, significa que Maven no está instalado o no está en el PATH de Windows.

## ✅ Solución: Ejecutar desde IntelliJ IDEA (RECOMENDADO)

Esta es la forma más fácil y común en Windows:

### Paso 1: Abrir el Proyecto en IntelliJ IDEA

1. Abre **IntelliJ IDEA**
2. **File → Open**
3. Selecciona la carpeta: `C:\Users\AGUSTIN\restaurant-management-system`
4. IntelliJ detectará automáticamente los módulos Maven

### Paso 2: Esperar a que IntelliJ Indexe el Proyecto

- IntelliJ descargará las dependencias automáticamente
- Espera a que termine (verás una barra de progreso abajo)

### Paso 3: Ejecutar el Microservicio

1. En el **Project Explorer** (panel izquierdo), navega a:
   ```
   microservices
   └── inventory-service
       └── src
           └── main
               └── java
                   └── com
                       └── tecsup
                           └── inventoryservice
                               └── InventoryServiceApplication.java
   ```

2. **Click derecho** en `InventoryServiceApplication.java`

3. Selecciona **Run 'InventoryServiceApplication'**

4. Espera a que inicie. Verás en la consola:
   ```
   Started InventoryServiceApplication in X.XXX seconds
   ```

### Paso 4: Verificar que Funciona

Abre en tu navegador:
- **http://localhost:8083/api/inventory/health**

Deberías ver:
```json
{
  "status": "UP",
  "service": "inventory-service"
}
```

## 🔧 Alternativa: Usar Maven Wrapper (si existe)

Si el proyecto tiene `mvnw.cmd`, puedes usarlo:

```powershell
cd microservices/inventory-service
.\mvnw.cmd spring-boot:run
```

Pero esto requiere que tengas Java instalado y configurado.

## 📝 Notas Importantes

1. **Orden de Inicio**:
   - ✅ Primero: Backend principal (puerto 8081)
   - ✅ Segundo: Microservicio (puerto 8083)
   - ✅ Tercero: Frontend (puerto 4321)

2. **Base de Datos**:
   - El backend principal debe estar corriendo primero
   - El microservicio usa la misma base de datos `restaurant_db`

3. **Puerto 8083**:
   - Asegúrate de que no haya otra aplicación usando este puerto

## 🐛 Si Hay Problemas

### Error: "Port 8083 already in use"
- Cierra otras aplicaciones que usen el puerto 8083
- O cambia el puerto en `application.properties`:
  ```properties
  server.port=8084
  ```

### Error: "Cannot connect to MySQL"
- Verifica que MySQL esté corriendo
- Verifica que el backend principal haya creado las tablas
- Revisa las credenciales en `application.properties`

### IntelliJ no encuentra el archivo
- Asegúrate de que el proyecto esté abierto correctamente
- Intenta **File → Invalidate Caches / Restart**

## ✅ Checklist

- [ ] IntelliJ IDEA abierto
- [ ] Proyecto importado correctamente
- [ ] Dependencias descargadas (Maven)
- [ ] Backend principal corriendo (puerto 8081)
- [ ] MySQL corriendo
- [ ] Microservicio ejecutado desde IntelliJ
- [ ] Health check funciona: http://localhost:8083/api/inventory/health

## 🎉 ¡Listo!

Una vez que veas "Started InventoryServiceApplication", el microservicio está funcionando y el frontend puede conectarse a él.


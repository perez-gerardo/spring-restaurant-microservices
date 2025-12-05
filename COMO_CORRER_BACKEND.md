# 🚀 Cómo Correr el Backend Principal

## 📍 Ubicación del Backend Principal

El backend principal está en:
```
src/main/java/com/tecsup/restaurantmanagementsystem/
└── RestaurantManagementSystemApplication.java
```

## ✅ Pasos para Ejecutar

### Paso 1: Encontrar el Archivo en IntelliJ

1. En el **Project Explorer** (panel izquierdo), navega a:
   ```
   src
     └── main
         └── java
             └── com
                 └── tecsup
                     └── restaurantmanagementsystem
                         └── RestaurantManagementSystemApplication.java
   ```

2. **Click derecho** en `RestaurantManagementSystemApplication.java`

3. Selecciona **Run 'RestaurantManagementSystemApplication'**

### Paso 2: Verificar que Funciona

En los logs deberías ver:
```
Tomcat started on port 8081 (http) with context path '/'
Started RestaurantManagementSystemApplication in X.XXX seconds
```

### Paso 3: Probar en el Navegador

Abre: **http://localhost:8081**

Deberías ver la página de login o el dashboard.

## 🔄 Orden Correcto de Ejecución

1. **Primero**: Backend Principal (puerto 8081)
   - Crea las tablas en la base de datos
   - Maneja autenticación
   - Maneja todas las operaciones CRUD

2. **Segundo**: Microservicio de Inventario (puerto 8083)
   - Usa las tablas creadas por el backend principal
   - Maneja solo la lógica de inventario

3. **Tercero**: Frontend (puerto 4321)
   - Se conecta a ambos servicios

## ✅ Verificación Rápida

### Backend Principal (8081)
- Health: http://localhost:8081/api/dashboard/stats
- Login: http://localhost:8081/login

### Microservicio (8083)
- Health: http://localhost:8083/api/inventory/health
- Insumos: http://localhost:8083/api/inventory/insumos

## 🐛 Si Hay Problemas

### Error: "Port 8081 already in use"
- Detén cualquier otra aplicación que use el puerto 8081
- O cierra otras instancias del backend que estén corriendo

### Error: "Cannot connect to MySQL"
- Verifica que MySQL esté corriendo (WAMP/XAMPP)
- Verifica las credenciales en `src/main/resources/application.properties`

### Error: "Table doesn't exist"
- Asegúrate de que el backend principal se ejecute primero
- El backend crea las tablas automáticamente

## 📝 Nota Importante

El backend principal debe ejecutarse **ANTES** que el microservicio porque:
- Crea las tablas en la base de datos
- El microservicio necesita que las tablas ya existan

## 🎉 ¡Listo!

Una vez que ambos estén corriendo:
- Backend principal: puerto 8081 ✅
- Microservicio: puerto 8083 ✅

Puedes ejecutar el frontend y todo debería funcionar correctamente.


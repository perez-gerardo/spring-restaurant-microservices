# Solución al Problema de CORS

## 🔧 Cambios Realizados

### 1. **SecurityConfig.java** - Configuración de CORS en Spring Security
- ✅ Agregado `CorsConfigurationSource` bean
- ✅ Configurado CORS para permitir `http://localhost:4321`
- ✅ Habilitado `allowCredentials(true)` para cookies de sesión
- ✅ Integrado CORS directamente en `SecurityFilterChain`

### 2. **CorsConfig.java** - Mejoras en el Filtro CORS
- ✅ Actualizado para aplicar a todas las rutas (`/**` en lugar de solo `/api/**`)
- ✅ Agregado `setMaxAge(3600L)` para cachear preflight requests
- ✅ Configurado métodos HTTP permitidos explícitamente

### 3. **Frontend (api.ts)** - Agregado `credentials: 'include'`
- ✅ Todas las funciones `fetch*` ahora incluyen `credentials: 'include'`
- ✅ Esto permite que las cookies de sesión se envíen correctamente

### 4. **Frontend (mesas/nuevo.astro)** - Agregado `credentials: 'include'`
- ✅ La petición POST para crear mesas ahora incluye credenciales

## 🚀 Cómo Probar

1. **Reinicia el backend Spring Boot:**
   ```bash
   # En IntelliJ IDEA o terminal
   mvn spring-boot:run
   ```

2. **Reinicia el frontend Astro:**
   ```bash
   cd frontend-flowbite
   npm run dev
   ```

3. **Prueba crear una mesa:**
   - Ve a `http://localhost:4321/crud/mesas/nuevo`
   - Llena el formulario
   - Haz clic en "Guardar Mesa"
   - Debería funcionar sin el error de CORS

## 🔍 Verificación

Si aún hay problemas, verifica:

1. **Backend está corriendo:**
   - Abre `http://localhost:8081/api/mesas` en el navegador
   - Deberías ver una respuesta JSON (aunque esté vacía)

2. **Consola del navegador:**
   - Abre DevTools (F12)
   - Ve a la pestaña "Network"
   - Intenta crear una mesa
   - Revisa si hay errores CORS en la petición

3. **Headers de respuesta:**
   - En la petición, verifica que los headers incluyan:
     - `Access-Control-Allow-Origin: http://localhost:4321`
     - `Access-Control-Allow-Credentials: true`

## 📝 Notas Importantes

- **CSRF está deshabilitado** en `SecurityConfig.java` (línea 45)
- **CORS está configurado en dos lugares:**
  - `SecurityConfig.java` (para Spring Security)
  - `CorsConfig.java` (filtro adicional)
- Esto asegura que CORS funcione incluso si Spring Security intenta bloquear las peticiones

## 🐛 Si Aún No Funciona

1. **Limpia el caché del navegador**
2. **Verifica que el backend esté en el puerto 8081**
3. **Verifica que el frontend esté en el puerto 4321**
4. **Revisa los logs del backend** para ver si hay errores


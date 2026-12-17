# 📋 Documentación del Sistema - Renta de Vehículos

Sistema de gestión de renta de vehículos con arquitectura separada:
- **Frontend:** Angular 17.3 (standalone components + Vite)
- **Backend:** Java 17 + Spring Boot 3 + Spring Security + JWT
- **Base de datos:** PostgreSQL 17

---

## 1. Instrucciones de Configuración

### Requisitos previos

| Componente | Versión | Propósito |
|------------|---------|-----------|
| Node.js | 18.20.8  | Ejecutar el frontend |
| npm | 10.x  | Gestión de paquetes frontend |
| Java JDK | 17 | Ejecutar el backend |
| Maven | 3.8+ | Construir y ejecutar el backend |
| PostgreSQL | 17 | Base de datos |

### Configuración del Backend

1. **Base de datos PostgreSQL:**

   Crear la base de datos y usuario:

   ```sql
   CREATE USER rentas WITH PASSWORD 'rentas123';
   CREATE DATABASE rentas_db OWNER rentas;
   GRANT ALL PRIVILEGES ON DATABASE rentas_db TO rentas;
   ```

   O bien, levantar PostgreSQL con Docker:

   ```bash
   docker-compose up -d
   ```

2. **Configurar credenciales de empleados:**

   El backend carga usuarios iniciales desde:
   `backend/src/main/resources/db/dml.sql`

   Los usuarios por defecto son:
   | Usuario | Rol | Contaseña |
   |---------|-----|-----------|
   | `jperez` | EMPLOYEE |password123|
   | `mlopez` | EMPLOYEE |password123|

   **Importante:** Las contraseñas deben estar hasheadas con BCrypt. Si creaste usuarios manualmente, asegúrate de almacenar el hash BCrypt, no texto plano.

   Para generar un hash BCrypt:
   ```bash
   # Con Node.js (desde la carpeta frontend)
   npm install bcryptjs --save-dev
   node -e "const bcrypt = require('bcryptjs'); bcrypt.hash('tu_password', 10).then(h => console.log(h))"
   ```

   Luego actualiza `dml.sql` con el hash generado.

3. **Ejecutar el backend:**

   ```bash
   cd backend
   mvn spring-boot:run
   ```

   El backend estará disponible en: `http://localhost:8080`

### Configuración del Frontend

1. **Instalar dependencias:**

   ```bash
   cd frontend
   npm install
   ```

2. **Ejecutar el frontend:**

   ```bash
   ng serve
   # o por puerto específico
   ng serve --port 4201
   ```

   El frontend estará disponible en: `http://localhost:4200`.

3. **CORS:**

   El backend está configurado para aceptar peticiones desde `http://localhost:4200` (`SecurityConfig.java`, línea 50). Si usas otro puerto, actualiza `allowedOrigins` en `SecurityConfig.java`.

---

## 2. Forma de Ejecución del Proyecto

### Opción A: Ejecución por separado (desarrollo)

```bash
# Terminal 1 - Backend
cd backend
mvn spring-boot:run

# Terminal 2 - Frontend
cd frontend
ng serve
```

Luego abre el navegador en: `http://localhost:4200`

### Opción C: Ejecución con Docker (base de datos)

```bash
# Desde la raíz del proyecto
docker-compose up -d
```

Esto levanta PostgreSQL en el puerto 5432.

### Flujo de uso

1. Abre `http://localhost:4200`
2. Se redirige automáticamente al login (`/login`)
3. Ingresa credenciales de un empleado válido (ej. `jperez` / su contraseña)
4. Al autenticarse, se redirige a `/clientes`
5. Desde el menú de navegación puedes acceder a:
   - Clientes
   - Vehículos
   - Categorías
   - Empleados
   - Rentas
   - Devoluciones
   - Reportes

---

## 3. Explicación General del Sistema

### Arquitectura general

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLIENTE (Navegador)                     │
│  Angular 17.3 + Vite  │  Puerto 4200                            │
│  - Componentes Standalone                                          │
│  - Servicios (AuthService, ApiService)                             │
│  - Interceptor JWT                                                 │
│  - Guards de autenticación                                         │
└─────────────────────────────────────────────────────────────────┘
                              │ HTTP/REST (JSON)
                              │ localhost:8080
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      SERVIDOR (Backend)                         │
│  Spring Boot 3 + Java 17  │  Puerto 8080                        │
│  - Controladores REST                                            │
│  - Servicios de negocio                                          │
│  - Spring Security + JWT                                         │
│  - Repositorios JPA                                              │
└─────────────────────────────────────────────────────────────────┘
                              │ JDBC
                              │ localhost:5432
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                     BASE DE DATOS                               │
│  PostgreSQL 17  │  rentas_db                                    │
│  - Tablas: empleado, cliente, vehiculo,                          │
│    categoria, renta, devolucion                                  │
└─────────────────────────────────────────────────────────────────┘
```

### Módulos del sistema

| Módulo | Descripción |
|--------|-------------|
| **Autenticación** | Login con JWT, generación de tokens, validación de credenciales |
| **Clientes** | CRUD de clientes (nombre, dirección, teléfono, fecha de nacimiento) |
| **Vehículos** | CRUD de vehículos (placa, marca, modelo, año, categoría, estado) |
| **Categorías** | CRUD de categorías de vehículos (nombre, descripción, tarifa base) |
| **Empleados** | CRUD de empleados del sistema (usuario, contraseña, rol) |
| **Rentas** | Gestión de rentas (cliente, vehículo, fechas, estado, total) |
| **Devoluciones** | Registro de devoluciones (kilometraje final, observaciones) |
| **Reportes** | Consultas y reportes del sistema |

### Flujo de autenticación

```
Usuario       Frontend              Backend (Spring Security)     Base de Datos
─────         ────────              ─────────────────────────     ─────────────
  │               │                           │                           │
  │── login() ───►│                           │                           │
  │               │── POST /auth/login ───────►│                           │
  │               │                           │── authenticate() ───────►│
  │               │                           │◄──── valid credentials   │
  │               │                           │                           │
  │               │                           │── generateToken()         │
  │               │                           │                           │
  │◄── 200 + token│                           │                           │
  │               │                           │                           │
  │── guardar en  │                           │                           │
  │   localStorage│                           │                           │
  │               │                           │                           │
  │── requests ──►│── Authorization: Bearer ──►│── JwtAuthenticationFilter │
  │   (protegidas)│    <token>               │── validar token          │
  │               │                           │                           │
  │◄── respuesta  │◄──── datos ──────────────┘                           │
```

---

## 4. Patrones de Diseño Utilizados

### 4.1 Standalone Components (Angular 17)

Cada componente es autónomo y no depende de `NgModule`. Declara sus propias importaciones (`CommonModule`, `RouterOutlet`, etc.).

**Archivos:** `app.component.ts`, todas las páginas (`*.page.ts`)

```
┌─────────────────────────────────────────┐
│         Componente Standalone            │
├─────────────────────────────────────────┤
│  @Component({                           │
│    standalone: true,                    │
│    imports: [CommonModule, ...]         │
│  })                                     │
│  export class MiComponent { }           │
└─────────────────────────────────────────┘
```

### 4.2 Repository Pattern (Backend)

Capa de abstracción sobre el acceso a datos usando Spring Data JPA.

**Archivos:** `EmpleadoRepository.java` y demás repositorios

```
┌─────────────────┐      ┌──────────────────┐      ┌─────────────────┐
│   Servicio      │─────►│   Repositorio    │─────►│  Base de Datos  │
│  (AuthService)  │      │  (JpaRepository) │      │   (PostgreSQL)  │
└─────────────────┘      └──────────────────┘      └─────────────────┘
```

### 4.3 Service Layer Pattern

Separación de la lógica de negocio de los controladores.

**Backend:** `AuthService.java`, `UserDetailsServiceImpl.java`  
**Frontend:** `AuthService.ts`, `ApiService.ts`

```
Controlador ──► Servicio ──► Repositorio ──► Base de datos
   (REST)       (negocio)     (acceso datos)
```

### 4.4 DTO Pattern (Data Transfer Objeto)

Objetos para transferir datos entre capas sin exponer entidades de dominio.

**Backend:** `LoginRequest`, `LoginResponse`  
**Frontend:** Interfaces en `models/index.ts` (`LoginRequest`, `LoginResponse`, `Cliente`, `Vehiculo`, etc.)

```
┌──────────────┐         ┌──────────────┐
│  Entidad     │         │     DTO      │
│  (JPA)       │         │  (Transfer)  │
│              │         │              │
│ - id         │         │ - username   │
│ - password   │───────►│ - token      │
│ - rol        │         │ - rol        │
└──────────────┘         └──────────────┘
```

### 4.5 HTTP Interceptor Pattern (Frontend)

Intercepta todas las peticiones HTTP para inyectar el token de autorización.

**Archivo:** `jwt.interceptor.ts`

```
┌─────────────────────────────────────────┐
│  Petición HTTP  ──►  jwtInterceptor     │
│                                         │
│  1. Lee token de localStorage           │
│  2. Agrega header Authorization: Bearer │
│  3. Pasa la petición al siguiente       │
└─────────────────────────────────────────┘
```

### 4.6 Route Guard Pattern (Frontend)

Protege rutas para que solo usuarios autenticados puedan acceder.

**Archivo:** `auth.guard.ts`

```
┌─────────────────────────────────────────┐
│  Intento de acceso a /clientes          │
│                                         │
│  auth.guard: ¿isAuthenticated()?        │
│         ├─ Sí  ──► Permite acceso       │
│         └─ No  ──► Redirige a /login    │
└─────────────────────────────────────────┘
```

### 4.7 JWT Authentication (Stateless)

Autenticación sin sesiones en el servidor. El cliente envía el token en cada petición.

**Backend:** `JwtService.java`, `JwtAuthenticationFilter.java`, `SecurityConfig.java`

```
┌─────────────────────────────────────────────────────────┐
│                    JWT Token                            │
│  ┌─────────────┬─────────────┬───────────────────────┐  │
│  │  Header     │  Payload    │  Signature            │  │
│  │  {"alg":    │  {"sub":    │  HMACSHA256(          │  │
│  │   "HS256"}  │   "jperez", │   base64(header) +    │  │
│  │             │   "iat":    │   base64(payload),    │  │
│  │             │   "exp":    │   secret)             │  │
│  │             │   1710000}  │                       │  │
│  └─────────────┴─────────────┴───────────────────────┘  │
└─────────────────────────────────────────────────────────┘
```

### 4.8 Singleton Pattern (Servicios provistos en root)

Los servicios de Angular y los beans de Spring son instancias únicas compartidas.

**Frontend:** `{ providedIn: 'root' }` en `@Injectable`  
**Backend:** `@Service`, `@Component`, `@Controller` (singleton por defecto en Spring)

### 4.9 Observer Pattern (Frontend)

`AuthService` usa `BehaviorSubject` para notificar cambios en el estado de autenticación.

**Archivo:** `auth.service.ts` (línea 11)

```
tokenSubject (BehaviorSubject) ──► getTokenObservable() ──► Componentes
      ▲                                              ▲
      │                                              │
      └── setToken() / logout() actualizan el valor ──┘
```

### 4.10 Provider Pattern (Angular 17)

Configuración centralizada de proveedores en `app.config.ts`.

```
appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideHttpClient(withInterceptors([jwtInterceptor]))
  ]
}
```

---

## 5. Estructura del Proyecto

```
proyecto-renta-vehículos/
├── docker-compose.yml              # PostgreSQL con Docker
├── DOCUMENTACION.md                # Este archivo
├── backend/
│   ├── pom.xml                     # Dependencias Maven
│   └── src/
│       └── main/
│           ├── java/com/axity/rentas/
│           │   ├── controller/     # Controladores REST (Auth, Vehiculo, Cliente, etc.)
│           │   ├── dto/            # Objetos de transferencia (LoginRequest, LoginResponse)
│           │   ├── modelo/         # Entidades JPA (Empleado, Cliente, Vehiculo, etc.)
│           │   ├── repository/     # Repositorios Spring Data JPA
│           │   ├── service/        # Servicios de negocio (AuthService, etc.)
│           │   └── security/       # JWT, filtros, configuración de seguridad
│           └── resources/
│               ├── application.properties  # Configuración (puerto 8080, BD, JWT)
│               └── db/
│                   ├── ddl.sql   # Esquema de base de datos
│                   └── dml.sql   # Datos semilla (usuarios, categorías, vehículos)
├── frontend/
│   ├── angular.json               # Configuración de Angular CLI
│   ├── package.json               # Dependencias npm (Angular 17.3)
│   ├── tsconfig.json
│   └── src/
│       ├── main.ts                # Bootstrap de la aplicación
│       ├── index.html
│       ├── styles.css
│       └── app/
│           ├── app.component.ts   # Componente raíz (standalone)
│           ├── app.config.ts      # Proveedores (router, HTTP con interceptor)
│           ├── app.routes.ts      # Definición de rutas con guards
│           ├── models/            # Interfaces TypeScript
│           ├── services/          # AuthService, ApiService genérico
│           ├── interceptors/      # jwt.interceptor.ts
│           ├── guards/            # auth.guard.ts
│           └── pages/             # Login, Clientes, Vehiculos, etc.
```

---

## 6. Endpoints Principales (Backend)

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| POST | `/auth/login` | Autenticación y obtención de token JWT | Público |
| GET | `/clientes` | Listar clientes | Autenticado |
| GET | `/vehiculos` | Listar vehículos | Autenticado |
| GET | `/categorias` | Listar categorías | Autenticado |
| GET | `/empleados` | Listar empleados | Autenticado |
| GET | `/rentas` | Listar rentas | Autenticado |
| GET | `/devoluciones` | Listar devoluciones | Autenticado |
| GET | `/reportes` | Obtener reportes | Autenticado |

Cada entidad también tiene sus endpoints individuales: `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`.

---

## 7. Variables de Entorno Importantes

### Backend (`application.properties`)
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/rentas_db
spring.datasource.username=rentas
spring.datasource.password=rentas123
server.port=8080
jwt.secret=mi-clave-secreta-para-jwt-de-almenos-256-bits-de-longitud
jwt.expiration=86400000
```

### Frontend (`api.service.ts` y `auth.service.ts`)
```typescript
const API_URL = 'http://localhost:8080';
```

---

## 8. Solución de Problemas Comunes

| Problema | Causa probable | Solución |
|----------|---------------|----------|
| "Bad credentials" en login | Contraseña no es hash BCrypt válido | Generar hash BCrypt y actualizar en BD o `dml.sql` |
| CORS error | Puerto del frontend no autorizado | Agregar puerto a `allowedOrigins` en `SecurityConfig.java` |
| 401 en peticiones protegidas | Token no enviado o expirado | Verificar `localStorage` y hacer login nuevamente |
| Puerto 4200 en uso | Otra instancia del frontend | Usar `ng serve --port 4201` |
| Error de Vite overlay | Caché corrupto | Borrar `node_modules`, `package-lock.json`, `.angular` y reinstalar |

---

## 9. Tecnologías Utilizadas

### Frontend
- Angular 17.3 (standalone components)
- TypeScript 5.4
- RxJS 7.8
- Vite (dev server)
- Zone.js 0.14

### Backend
- Java 17
- Spring Boot 3
- Spring Security
- Spring Data JPA
- JWT (jsonwebtoken)
- PostgreSQL Driver
- BCrypt (password encoder)

### Base de Datos
- PostgreSQL 17

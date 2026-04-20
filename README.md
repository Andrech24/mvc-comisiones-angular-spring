# MVC Comisiones - Angular + Spring Boot + Supabase

Proyecto base para replicar el ejercicio MVC de cálculo de comisiones de vendedores por rango de fechas.

## Arquitectura
- **Vista:** Angular
- **Controlador / lógica:** Spring Boot
- **Modelo / base de datos:** Supabase PostgreSQL

## Qué hace
- Permite ingresar una fecha de inicio y una fecha de fin.
- Consulta las ventas en ese rango.
- Calcula la comisión de cada vendedor según reglas configuradas.
- Muestra los resultados en pantalla.

---

## 1) Base de datos en Supabase
Crea estas tablas y luego inserta datos de prueba usando el archivo `database.sql`.

Tablas:
- `vendedor`
- `venta`
- `regla`

### Estructura lógica
- Un vendedor tiene muchas ventas.
- Cada venta tiene un monto.
- Cada regla indica desde qué monto aplica y qué porcentaje de comisión se usa.

### Regla de negocio
Se toma la regla con el **monto mínimo más alto** que sea menor o igual al monto de la venta.

Ejemplo:
- 500 -> 4%
- 800 -> 6%
- 1000 -> 8%
- Venta de 1200 => aplica 8%

---

## 2) Backend (Spring Boot)

### Requisitos
- Java 17+
- Maven 3.9+

### Configuración
Edita `backend/src/main/resources/application.properties` o usa variables de entorno:
- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`
- `CORS_ALLOWED_ORIGINS`

Ejemplo de URL de Supabase PostgreSQL:
```properties
jdbc:postgresql://db.TU-PROYECTO.supabase.co:5432/postgres?sslmode=require
```

### Ejecutar backend
Desde la carpeta `backend`:
```bash
mvn spring-boot:run
```

El backend corre en:
```text
http://localhost:8080
```

### Endpoint principal
```text
POST /api/comisiones
```
Body:
```json
{
  "fechaInicio": "2025-06-01",
  "fechaFin": "2025-06-30"
}
```

---

## 3) Frontend (Angular)

### Requisitos
- Node.js 20+
- Angular CLI 18+ (o versión cercana)

### Configuración
Edita:
```text
frontend/src/environments/environment.ts
```
Cambia:
```ts
apiUrl: 'http://localhost:8080/api'
```
por la URL de tu backend cuando hagas deploy.

### Instalar y ejecutar
Desde la carpeta `frontend`:
```bash
npm install
npm start
```

El frontend corre en:
```text
http://localhost:4200
```

---

## 4) Deploy en Render

### Backend
Crear un **Web Service**.

**Build Command:**
```bash
mvn clean package
```

**Start Command:**
```bash
java -jar target/comisiones-0.0.1-SNAPSHOT.jar
```

Variables de entorno:
- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`
- `CORS_ALLOWED_ORIGINS`

### Frontend
Crear un **Static Site**.

**Build Command:**
```bash
npm install && npm run build
```

**Publish Directory:**
```text
dist/frontend/browser
```

> Si Angular genera otra carpeta, usa la que aparezca dentro de `dist/`.

---

## 5) Entregables
- Link del repositorio GitHub
- Link del backend desplegado
- Link del frontend desplegado
- Video explicativo

---

## 6) Qué explicar en el video
1. Objetivo del proyecto.
2. Cómo se aplica MVC.
3. Tablas en Supabase.
4. Entidades, repository, service y controller en Spring Boot.
5. Componente y servicio HTTP en Angular.
6. Prueba del cálculo por fechas.
7. GitHub.
8. Deploy en Render.

---

## 7) Carpeta del proyecto
```text
mvc-comisiones-angular-spring/
├── backend/
├── frontend/
├── database.sql
└── README.md
```

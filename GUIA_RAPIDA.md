# Guía rápida · dónde está cada cosa

Antes de empezar: en el panel izquierdo cambia la vista de **Android** a **Project**
(menú desplegable arriba del árbol). Así aparece la carpeta `backend/` con la API y la base de datos.

## Atajos de Android Studio (Windows)

| Atajo | Para qué sirve |
| --- | --- |
| `Shift` `Shift` (dos veces) | Buscar cualquier cosa: archivo, clase, función |
| `Ctrl + Shift + N` | Abrir un archivo por su nombre (ej. `db.js`, `LoginFragment`) |
| `Ctrl + G` | Ir a una línea del archivo abierto (ej. `26`) |
| `Ctrl + Shift + F` | Buscar un texto en todo el proyecto (ej. `P5`, `bcrypt`, `FOR UPDATE`) |
| `Ctrl + F` | Buscar dentro del archivo abierto |
| `Ctrl + clic` o `Ctrl + B` | Saltar a donde está definida una función o clase |
| `Alt + F7` | Ver dónde se usa una función |
| `Ctrl + F12` | Lista de funciones del archivo abierto |
| `Ctrl + E` | Archivos abiertos hace poco |
| `Ctrl + Alt + ←` | Volver al lugar anterior |
| `Alt + 1` | Mostrar u ocultar el panel Project |
| `Shift + F10` | Ejecutar la app en el emulador |
| `F11` / `Shift + F11` | Poner un marcador en una línea / ver todos los marcadores |

**Truco:** los comentarios del código llevan la etiqueta del punto de la presentación.
Con `Ctrl + Shift + F` escribe `P4`, `P5` o `P6` y salen todos los archivos de ese punto.

## Cómo están puestos los comentarios (atajos de cada parte)

| Dónde | Qué dice | Atajo para usarlo |
| --- | --- | --- |
| Primera línea de cada archivo | Qué hace el archivo (y su punto P1…P10) | `Ctrl + Shift + N` y escribes el nombre |
| Encima o al lado de **cada función** | Qué hace esa función en una frase | `Ctrl + F12` lista todas las funciones del archivo |
| Al lado de cada `class …Fragment` | Qué diseño XML usa (`diseño: res/layout/…`) | `Ctrl + clic` sobre `R.layout.…` abre el XML |
| Primera línea de cada XML de `res/layout` | Qué pantalla es y qué archivo Kotlin la usa | `Ctrl + Shift + N` → `fragment_login.xml` |
| Al lado de cada ruta en `ApiService.kt` y `routes/*.js` | La ruta completa: `POST /api/v1/auth/login` | `Ctrl + Shift + F` → `/api/v1/auth` |
| Pruebas (`app/src/test`, `backend/test`) | `Prueba: …` en español | `Ctrl + Shift + F` → `Prueba:` |

Búsquedas útiles con `Ctrl + Shift + F`:

- `P5` → todo el login (pantalla, ViewModel, repositorio, API y sesión).
- `// POST /api/v1` → todas las rutas que crean o envían datos.
- `diseño:` → qué XML usa cada pantalla.
- `se usa en` → desde un XML, qué Kotlin lo usa.

Los comentarios no movieron ninguna línea de código Kotlin, JavaScript ni SQL:
los números de línea de las diapositivas siguen siendo los mismos.

## Si el profesor pregunta…

| Pregunta | Archivo | Líneas |
| --- | --- | --- |
| **P1** ¿Cómo está organizada la app? | `app/src/main/java/com/rescate/app/` → `ui/` (pantallas), `data/` (datos), `util/` | — |
| **P2** ¿Dónde están las tablas? | `backend/db/schema.sql` (23 tablas) | usuarios 19, packs 136, reservas 175, pagos 195 |
| **P2** ¿Dónde se guarda la contraseña? | `backend/db/schema.sql` columna `hash_contrasena` | 26 |
| **P2** ¿Y el trigger del promedio? | `backend/db/schema.sql` | 275–300 |
| **P4** ¿Dónde se conecta la API a la BD? | `backend/src/db.js` | Pool 3–7, `query` 11, `tx` 13–26 |
| **P4** ¿De dónde sale la URL de la BD? | `backend/.env` (no se sube) · plantilla `backend/.env.example` | — |
| **P4** ¿Cómo pruebo que conecta? | `backend/src/index.js` ruta `/api/v1/health` | 20–27 |
| **P4** ¿Dónde se valida que exista el .env? | `backend/src/index.js` | 1–7 |
| **P4** ¿Cómo se conecta la app a la API? | `data/remote/ApiClient.kt` (Retrofit + OkHttp) | 24–53 |
| **P4** ¿Dónde está la URL de la API? | `app/build.gradle.kts` `API_BASE_URL` | 19 |
| **P4** ¿Hay base de datos en el celular? | `data/local/RescateDbHelper.kt` (SQLite) | 11–29 |
| **P5** ¿Dónde está el login (pantalla)? | `ui/auth/LoginFragment.kt` → `submit()` | 86–99 |
| **P5** ¿Qué pasa al responder el login? | `ui/auth/LoginFragment.kt` → `observe` | 60–71 |
| **P5** ¿Quién llama a la API? | `data/repository/AuthRepository.kt` → `login()` | 21–40 |
| **P5** ¿Dónde se valida el correo? | `ui/auth/Validators.kt` | 6 |
| **P5** ¿Login en la API? | `backend/src/routes/auth.js` `POST /auth/login` | 20–31 |
| **P5** ¿Dónde está bcrypt? | `backend/src/routes/auth.js` | compare 26, hash 47 |
| **P5** ¿Dónde se crea el token JWT? | `backend/src/auth.js` → `createSession` | 9–17 |
| **P5** ¿Dónde se guarda el token en el celular? | `data/local/SessionManager.kt` | 17–19 |
| **P6** ¿Cómo evitan que dos reserven el último pack? | `backend/src/routes/reservations.js` (`FOR UPDATE`) | 20–48 |
| **P6** ¿Dónde está el cronómetro de 3 min? | `ui/reserve/ReservationFlowViewModel.kt` | 59–82, `HOLD_SECONDS` 133 |
| **P6** ¿Qué pasa si no paga a tiempo? | `backend/src/jobs.js` → `releaseExpiredHolds` | 4–31 |
| **P6** ¿Dónde se registra el Yape? | `backend/src/routes/reservations.js` `POST /:id/yape` | 50–76 |
| **P6** ¿Cómo aprueba o rechaza el comercio? | `backend/src/routes/merchant.js` → `reviewPayment` | 101–121 |
| **P6** ¿Cómo se entrega con QR? | `backend/src/routes/merchant.js` (pickup) · `ui/merchant/OrdersFragment.kt` | 126–143 · 110–145 |
| **P6** ¿Calificar y reclamar? | `backend/src/routes/ratings.js` · `backend/src/routes/complaints.js` | 18 · 31 |
| **P8** ¿Qué librerías usa la app? | `app/build.gradle.kts` · versiones en `gradle/libs.versions.toml` | 43–83 |
| **P8** ¿Qué librerías usa la API? | `backend/package.json` | 15–23 |
| ¿Modo demo o real? | `app/build.gradle.kts` `DEMO_MODE` | 21 |
| ¿Dónde están las pruebas? | `app/src/test` (16 JUnit) · `app/src/androidTest/LoginFlowTest.kt` (2 Espresso) · `backend/test/api.test.js` (10) | — |

Las rutas que empiezan con `ui/`, `data/` o `util/` están dentro de
`app/src/main/java/com/rescate/app/`.

## Cómo correr la app para la demo

1. Abrir la carpeta del proyecto en Android Studio y esperar el **Gradle Sync**.
2. Encender el emulador (Device Manager → ▶).
3. `Shift + F10` para instalar y abrir la app.
4. Modo demo: cualquier correo válido y contraseña de 6 o más caracteres.
   Contraseña `error` muestra la alerta de login fallido.

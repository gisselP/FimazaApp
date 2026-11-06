# FimazaApp

Aplicación móvil nativa para Android desarrollada en **Kotlin** que permite a la marca de calzado deportivo **Fimaza** gestionar reservas de productos, consultar el catálogo y ubicar los puntos de entrega en un mapa.

> Proyecto adaptado a los criterios de evaluación de la asignatura: pantallas, navegación, Material Design y funcionalidades del dispositivo (ubicación y Google Maps).

## Requisitos

- Android Studio (versión compatible con AGP 9.x)
- JDK 17 o superior (Android Studio incluye JBR)
- Android SDK Platform 37
- Emulador o dispositivo físico con Android 6.0 (API 23) o superior
- Cuenta/API Key de **Google Maps SDK for Android** para visualizar el mapa

## Funcionalidades

- Splash de bienvenida y Login con validaciones visuales.
- Home con catálogo de productos Fimaza.
- Listado de reservas con `RecyclerView` + `MaterialCardView`.
- Creación de reservas con `TextInputLayout` y validaciones.
- Detalle de reserva con envío de datos entre pantallas.
- Mapa de Google con el punto de entrega y solicitud de permisos de ubicación.
- Navegación mediante `DrawerLayout`, Fragments y Activities.
- Material Design: `Toolbar`, `TextInputLayout`, `RecyclerView`, `CardView`, `FloatingActionButton`, Material Icons.

## Modelo de reserva

| Campo | Descripción |
|---|---|
| `id` | Identificador de la reserva |
| `clienteNombre` | Nombre del cliente |
| `telefono` | Teléfono de contacto |
| `producto` | Producto de calzado reservado |
| `talla` | Talla solicitada |
| `fechaReserva` | Fecha de la reserva (AAAA-MM-DD) |
| `cantidadPares` | Cantidad de pares |
| `estadoReserva` | `PENDIENTE`, `CONFIRMADO`, `FINALIZADO` |
| `puntoEntrega` | Tienda o punto de entrega |
| `latitud` / `longitud` | Coordenadas del punto de entrega |

## Instalación

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/gisselP/FimazaApp.git
   cd FimazaApp
   ```

2. Abrir el proyecto en Android Studio y dejar que Gradle sincronice.

3. Configurar la API Key de Google Maps en `local.properties` (no se sube al repositorio):

   ```properties
   sdk.dir=/ruta/a/tu/Android/Sdk
   MAPS_API_KEY=TU_API_KEY_DE_GOOGLE_MAPS
   ```

   Si no se configura la clave, la app compila y funciona, pero el mapa se mostrará vacío.

## Ejecución

- Desde Android Studio: seleccionar el módulo `app` y presionar **Run**.
- Desde terminal:

  ```bash
  ./gradlew :app:assembleDebug
  ./gradlew :app:installDebug
  ```

## Flujo de prueba

1. Abrir la app: se muestra el **Splash** durante 2 segundos.
2. Iniciar sesión con:
   - Usuario: `admin`
   - Contraseña: `1234`
3. En el **Home** se muestra el catálogo de productos.
4. Abrir el menú lateral → **Reservas** para ver el listado (`RecyclerView`).
5. Tocar el botón **+** (FAB) y registrar una nueva reserva.
   - En **Fecha de reserva**, tocar el campo para elegir la fecha desde un calendario.
   - Probar a guardar con campos vacíos para ver las validaciones.
   - Al guardar correctamente, la reserva aparece al inicio de la lista con estado `PENDIENTE`.
6. Tocar una reserva para abrir el **detalle**.
7. Presionar **Ver ubicación en el mapa**:
   - Aceptar o denegar el permiso de ubicación para comprobar ambos flujos.
   - Se muestra el marcador del punto de entrega.
   - El botón flotante centra el mapa en la ubicación actual (si hay permiso).

## Estructura del proyecto

```
app/src/main/java/com/example/fimazaapp/
  SplashActivity.kt          Pantalla de bienvenida
  LoginActivity.kt           Login con validaciones
  MainActivity.kt            Drawer + navegación por Fragments
  InicioFragment.kt          Home / catálogo
  ReservasFragment.kt        Listado con RecyclerView
  ReservaAdapter.kt          Adapter del listado
  DetalleReservaActivity.kt  Detalle de la reserva
  NuevaReservaActivity.kt    Formulario de reserva
  MapaActivity.kt            Google Maps + permisos de ubicación
  data/                      Modelo y repositorio de reservas
```

## Notas

- Las reservas se almacenan en memoria (`ReservaRepository`). Al cerrar la app se reinician los datos de ejemplo.
- Las credenciales del login son demostrativas.

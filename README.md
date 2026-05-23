# JCFormApp

Aplicación Android construida con Kotlin y Jetpack Compose para practicar la creación de formularios, validaciones de entrada, manejo de estado en UI y simulación de operaciones asincrónicas.

La app permite completar un formulario de registro con:

- Nombre
- Apellido
- Altura
- Fecha de nacimiento
- Ocupación
- Notas
- Aceptación de condiciones

Al guardar, la interfaz muestra una pantalla de procesamiento para simular la espera de una respuesta remota y luego presenta un diálogo con la información cargada.

## Objetivo del proyecto

Este proyecto está orientado al aprendizaje. Su foco principal es mostrar:

- Uso de Jetpack Compose para construir UI declarativa
- Manejo de estado con `remember` y `mutableStateOf`
- Comunicación entre composables mediante callbacks
- Organización del código por responsabilidad
- Uso de coroutines para simular latencia de servidor

## Stack técnico

- Kotlin
- Android SDK
- Jetpack Compose
- Material 3
- Kotlin Coroutines
- Gradle Kotlin DSL

Requisitos actuales del proyecto:

- `minSdk = 26`
- `targetSdk = 36`
- Java 11

## Arquitectura general

La app sigue una estructura simple, orientada a UI local y aprendizaje. No implementa una arquitectura multicapa completa con ViewModel, repositorios o fuente de datos remota real. En su estado actual, la lógica está separada por paquetes según responsabilidad.

Flujo principal:

1. `MainActivity` monta el contenido Compose y coordina el diálogo final.
2. `MainView` administra el estado del formulario.
3. Los composables de `components` renderizan campos y controles reutilizables.
4. Al guardar, se lanza una coroutine para simular una espera de servidor.
5. Finalizada la espera, se crea el objeto `User` y se devuelve al nivel superior mediante `onSave`.

## Separación de lógica por packages

### `com.example.jcformapp`

Contiene el punto de entrada de la app:

- `MainActivity.kt`

Responsabilidades:

- Inicializar el tema
- Montar `MainView`
- Recibir el resultado del formulario
- Abrir el diálogo de confirmación
- Limpiar el formulario cuando corresponde

### `com.example.jcformapp.screens`

Contiene las pantallas o composables de nivel de pantalla:

- `MainScreen.kt`

Responsabilidades:

- Orquestar el formulario completo
- Mantener estado de UI con `remember`
- Validar si el usuario puede guardar
- Lanzar la operación asincrónica de guardado simulado
- Mostrar el overlay de procesamiento

### `com.example.jcformapp.components`

Contiene composables reutilizables:

- `CustomTextField.kt`
- `CustomDateTextField.kt`
- `DateField.kt`
- `CustomDIalog.kt`
- `ProcessingScreen.kt`
- `RadioButtonProfiles.kt`

Responsabilidades:

- Encapsular piezas de UI reutilizables
- Reducir complejidad visual en la pantalla principal
- Exponer eventos hacia arriba mediante callbacks

### `com.example.jcformapp.model`

Contiene los modelos del dominio local:

- `User.kt`

Responsabilidades:

- Representar los datos del usuario cargados en el formulario

### `com.example.jcformapp.utils`

Contiene funciones auxiliares:

- `FormUtils.kt`

Responsabilidades:

- Formateo de fechas
- Conversión de datos para mostrar en UI
- Generación del texto final mostrado en el diálogo

### `com.example.jcformapp.fake_data`

Contiene utilidades para simular comportamiento externo:

- `FakeData.kt`

Responsabilidades:

- Simular latencia usando tiempos aleatorios
- Emular una respuesta de servidor sin integrar backend real

### `com.example.jcformapp.ui.theme`

Contiene el tema visual de Compose:

- `Theme.kt`
- `Type.kt`
- `Color.kt`

Responsabilidades:

- Centralizar colores, tipografías y estilo general

## Estado y comunicación entre composables

La app utiliza un enfoque de state hoisting sencillo:

- El estado principal vive en `MainView`
- Los composables hijos reciben valores por parámetros
- Los composables hijos notifican cambios con callbacks

Ejemplos:

- `RadioButtonProfiles` recibe `selectedOption` y expone `onOptionSelected`
- `CustomTextField` emite los cambios de texto hacia el composable padre
- `CustomDateTextField` delega la apertura del selector de fecha

Este enfoque mantiene la UI predecible y hace más fácil seguir el flujo de datos.

## Implementación de coroutines para simular respuesta de servidor

La simulación asincrónica ocurre en dos puntos:

### 1. Scope de UI en la pantalla principal

En `MainScreen.kt` se usa:

- `rememberCoroutineScope()`
- `scope.launch { ... }`

Esto permite lanzar una tarea asincrónica atada al ciclo de vida del composable.

### 2. Latencia simulada

En `fake_data/FakeData.kt` existen funciones `suspend`:

- `delay()`
- `simulateDelayLong()`

Estas funciones usan `kotlinx.coroutines.delay(...)` con tiempos aleatorios para emular una llamada remota.

### Flujo de guardado simulado

Cuando el usuario presiona guardar:

1. `MainView` ejecuta `onSaveData()`
2. Se lanza una coroutine con `scope.launch`
3. `isProcessing` pasa a `true`
4. Se llama a `simulateDelayLong()`
5. La UI muestra `ProcessingView`
6. Se construye el objeto `User`
7. Se invoca `onSave(user)`
8. `isProcessing` vuelve a `false`

Este patrón es útil para practicar:

- Operaciones asincrónicas
- Feedback visual durante cargas
- Separación entre evento de UI y trabajo suspendido

Importante: esto no reemplaza una integración real con API. Solo simula la experiencia de espera de red.

## Validaciones y comportamiento de la UI

La pantalla principal controla distintas reglas de interacción:

- Los campos obligatorios deben tener contenido
- La altura usa validación numérica
- El botón de guardar depende de `canRegister`
- El guardado requiere aceptar condiciones
- La UI adapta visibilidad de botones según el teclado

## Ejecución del proyecto

1. Abrir el proyecto en Android Studio.
2. Sincronizar Gradle.
3. Ejecutar la app en un emulador o dispositivo con Android API 26 o superior.

## Posibles mejoras futuras

- Incorporar `ViewModel`
- Mover estado fuera de la pantalla
- Agregar capa `repository`
- Reemplazar la simulación por un servicio real
- Añadir tests de UI y unitarios
- Mejorar validaciones y mensajes de error

## Uso educativo

Este repositorio fue creado con fines de práctica y aprendizaje. Revisar el archivo [LICENSE](LICENSE) para las restricciones de uso.

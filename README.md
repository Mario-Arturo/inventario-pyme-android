# Inventario PyME

Aplicación móvil desarrollada en Android con Kotlin y Jetpack Compose para la gestión básica de productos de pequeñas y medianas empresas (PyMEs).

Este proyecto comenzó como parte de la materia **Desarrollo de Aplicaciones Móviles I** y fue ampliado durante **Desarrollo de Aplicaciones Móviles II**, incorporando nuevas funcionalidades para mejorar la experiencia de usuario y la persistencia de preferencias.

## Funcionalidades

### Desarrollo de Aplicaciones Móviles I

- Inicio de sesión.
- Listado de productos.
- Registro de nuevos productos.
- Navegación entre pantallas.
- Arquitectura MVVM.

### Desarrollo de Aplicaciones Móviles II

- **Onboarding:** tres pantallas de bienvenida que presentan las principales características de la aplicación.
- **SharedPreferences:** almacenamiento local de preferencias para recordar si el usuario ya completó el onboarding.
- Omisión automática de las pantallas de bienvenida en aperturas posteriores.
- Opción para omitir el onboarding o completarlo mediante el botón correspondiente.

## Tecnologías utilizadas

- Kotlin.
- Jetpack Compose.
- Material 3.
- Android Studio.
- Navigation Compose.
- SharedPreferences.
- Arquitectura MVVM.

## Inicio de sesión de demostración

Para acceder a la aplicación se pueden utilizar las siguientes credenciales:

- **Usuario:** admin
- **Contraseña:** 1234

## Cómo probar las nuevas funcionalidades

1. Instalar y ejecutar la aplicación.
2. En el primer inicio aparecerán las tres pantallas del onboarding.
3. Navegar mediante el botón "Siguiente" o utilizar "Omitir".
4. Al pulsar "Comenzar" u "Omitir", se guardará la preferencia de onboarding completado.
5. La aplicación mostrará la pantalla de inicio de sesión.
6. Cerrar y abrir nuevamente la aplicación para comprobar que el onboarding ya no aparece.
7. Para repetir la prueba, borrar los datos de almacenamiento de la aplicación desde los ajustes de Android.

## Estructura del proyecto

La aplicación utiliza una organización basada en MVVM:

- `model`: modelos de datos de productos y usuarios.
- `view`: pantallas y navegación de la aplicación.
- `viewmodel`: lógica de presentación y gestión de datos.
- `data`: administración de preferencias locales.

## Autor

Mario Arturo López Paredes
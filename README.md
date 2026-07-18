# Registro de Empleados — Examen Final IAPDM

Aplicación Android desarrollada en **Kotlin + Jetpack Compose** para el registro
y gestión de empleados de una empresa.

## Estructura del proyecto

```
app/src/main/java/com/ipdm/registroempleados/
├── MainActivity.kt                  # Activity principal, ciclo de vida y logging
├── data/
│   └── Employee.kt                  # Modelo de datos del empleado
└── ui/
    ├── EmployeeRegistrationScreen.kt # Formulario + LazyColumn + LazyRow + eliminar
    └── theme/
        ├── Color.kt                 # Paleta de colores claro/oscuro
        ├── Theme.kt                 # Tema Material 3 (soporta light/dark)
        └── Type.kt                  # Tipografía
```

## Funcionamiento

- **Formulario**: campos de texto (`OutlinedTextField` con íconos) para
  nombre, cargo, departamento, salario y fecha de contratación, dentro de
  una tarjeta con color de fondo diferenciado. Al presionar "Registrar
  Empleado" se agrega a la lista y se limpian los campos.
- **Lista de empleados**: un `LazyColumn` muestra cada empleado en una
  `Card` elevada. Dentro de cada card, el nombre aparece destacado arriba
  (con ícono), separado por una línea divisoria, y un `LazyRow` con
  `AssistChip` muestra cargo, departamento, salario y fecha. Abajo hay un
  botón "Eliminar" (con ícono) que quita ese empleado de la lista.
- **Estado vacío**: si todavía no hay empleados cargados, se muestra un
  mensaje amigable en vez de una lista en blanco.
- **Diseño responsivo**: toda la pantalla (formulario + lista) es un único
  `LazyColumn`, que scrollea como una sola unidad sin importar el tamaño ni
  la orientación de la pantalla. El contenido se centra y limita a un ancho
  máximo (640dp), por lo que se ve bien tanto en celulares angostos como en
  tablets o pantallas grandes, y en orientación horizontal (landscape) se
  puede seguir bajando para ver todos los campos y empleados. Los campos de
  salario y fecha se acomodan en una fila usando `weight()` para repartir
  el espacio proporcionalmente.
- **Barra superior**: `Scaffold` con `TopAppBar` centrado, con color de la
  paleta del tema (cambia según claro/oscuro).
- **Tema claro/oscuro**: `RegistroEmpleadosTheme` en `Theme.kt` define un
  `lightColorScheme` y un `darkColorScheme`, y cambia automáticamente según
  el modo del sistema (o color dinámico en Android 12+).
- **Ciclo de vida**: `MainActivity` sobrescribe `onStart()`, `onStop()` y
  `onDestroy()`, registrando `Log.i(TAG, "nombre del método")` en cada uno.

## Cómo ejecutar

1. Crear un proyecto nuevo en Android Studio con plantilla **Empty Activity
   (Compose)**, con package name `com.ipdm.registroempleados`.
2. Copiar las carpetas `data/` y `ui/` dentro de tu paquete (actualizá los
   `package` y los `import` si usás un nombre de paquete distinto).
3. Reemplazar el `MainActivity.kt` generado por el de este proyecto.
4. En `app/build.gradle.kts`, agregar la dependencia de íconos de Material
   si no está: `implementation("androidx.compose.material:material-icons-core")`.
5. Verificar que `compileSdk` esté en 37 (o superior) en `app/build.gradle.kts`.
6. Sincronizar el proyecto (Sync Now) y ejecutar en un emulador o
   dispositivo físico (▶ Run).

## Autor

Elias Misael Mereles Alcaraz

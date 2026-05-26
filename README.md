# ScreenPlayTaller – Automatización con Patrón Screenplay

Proyecto de automatización de pruebas web usando **Serenity BDD + Cucumber + Patrón Screenplay** sobre el sitio [automationexercise.com](https://automationexercise.com).

---

## Requisitos previos

| Herramienta | Versión mínima |
|---|---|
| Java (JDK) | 17 |
| Google Chrome | Cualquier versión reciente |
| Conexión a internet | Requerida (sitio en la nube) |

> El ChromeDriver se descarga automáticamente. No es necesario instalarlo.

---

## Estructura del proyecto

```
src/
├── main/java/.../
│   ├── tasks/           → Acciones del actor (Login, Register, SearchProduct, AddToCart, NavigateTo)
│   ├── questions/       → Verificaciones (IsLoggedIn, CountOf)
│   ├── userinterfaces/  → Locators XPath de cada página
│   └── models/          → Modelos de datos (UserModel)
└── test/
    ├── java/.../
    │   ├── runners/         → Runner de Cucumber
    │   └── stepdefinitions/ → Definiciones de pasos
    └── resources/features/
        ├── register/    → Registro de usuario
        ├── login/       → Autenticación
        ├── products/    → Búsqueda de productos
        └── cart/        → Carrito de compras
```

---

## Comandos para ejecutar desde la terminal

> Abre una terminal (PowerShell o CMD) en la carpeta raíz del proyecto.

### Ejecutar TODAS las pruebas

```bat
.\gradlew.bat test
```

### Ejecutar solo las pruebas @smoke

```bat
.\gradlew.bat test -Dcucumber.filter.tags="@smoke"
```

### Ejecutar por funcionalidad

```bat
# Solo registro de usuario
.\gradlew.bat test -Dcucumber.filter.tags="@registro"

# Solo login (escenarios negativos)
.\gradlew.bat test -Dcucumber.filter.tags="@login"

# Solo búsqueda de productos
.\gradlew.bat test -Dcucumber.filter.tags="@products"

# Solo carrito de compras
.\gradlew.bat test -Dcucumber.filter.tags="@cart"
```

### Combinar tags (AND / OR)

```bat
# Pruebas smoke de productos O carrito
.\gradlew.bat test -Dcucumber.filter.tags="@smoke and (@products or @cart)"

# Excluir escenarios negativos
.\gradlew.bat test -Dcucumber.filter.tags="not @negative"
```

### Ejecutar en modo headless (sin abrir el navegador)

Descomenta la línea `#headless.mode = true` en `src/test/resources/serenity.conf`:

```hocon
headless.mode = true
```

Luego ejecuta normalmente:

```bat
.\gradlew.bat test
```

---

## Generar el reporte HTML de Serenity

Después de ejecutar las pruebas, genera el reporte con:

```bat
.\gradlew.bat aggregate
```

El reporte queda en:

```
target/site/serenity/index.html
```

Ábrelo en cualquier navegador para ver los resultados detallados con capturas de pantalla.

---

## Escenarios disponibles

| Feature | Tag | Escenarios |
|---|---|---|
| Registro | `@registro` | Registro exitoso, registro + login |
| Login | `@login` | Login inválido (×3 escenarios) |
| Productos | `@products` | Búsqueda (×5 escenarios) |
| Carrito | `@cart` | Agregar 1 y 2 productos |

**Total: 13 escenarios**

---

## Notas importantes

- **Email único por ejecución**: Los escenarios de registro generan un email con timestamp (`auto_1234567890@test.com`) para evitar conflictos con cuentas existentes.
- **Reintento de pruebas**: Si una prueba de registro falla por problemas de red, vuelve a ejecutar el comando normalmente.
- **Chrome incógnito**: El navegador abre en modo incógnito por defecto (configurado en `serenity.conf`).

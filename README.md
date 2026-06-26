# Trainer League - App Android

Aplicación móvil en **Kotlin** para registrar entrenadores de la liga. Permite armar un equipo de hasta **6 Pokémon** desde un catálogo y guardar el registro en la nube con **MockAPI**.

## Requisitos

- [Android Studio](https://developer.android.com/studio) (Hedgehog o superior recomendado)
- JDK 17
- Conexión a internet (catálogo desde [PokéAPI](https://pokeapi.co/) y registro en MockAPI)

## Configuración de MockAPI

1. Crea una cuenta en [mockapi.io](https://mockapi.io/).
2. Crea un proyecto y agrega un recurso llamado **`trainers`** con estos campos:
   - `name` (String)
   - `pokemon` (String) — lista de nombres separados por coma, ej: `Pikachu,Charizard,Bulbasaur`
3. Copia la URL base de tu proyecto (ej: `https://6789abcd.mockapi.io`).
4. En `gradle.properties`, reemplaza el valor de `MOCKAPI_BASE_URL`:

```properties
MOCKAPI_BASE_URL=https://TU_PROJECT_ID.mockapi.io
```

## Abrir en Android Studio

1. Clona o descarga este repositorio.
2. Abre Android Studio → **File → Open** → selecciona la carpeta raíz del proyecto.
3. Espera a que Gradle sincronice las dependencias.
4. Conecta un dispositivo o inicia un emulador.
5. Ejecuta la app con el botón **Run**.

## Uso de la aplicación

1. Ingresa el **nombre del entrenador**.
2. Explora el **catálogo de Pokémon** (generación 1, 151 Pokémon).
3. Toca **Agregar** para incluir Pokémon en el equipo.
4. La app **no permite más de 6 Pokémon** por entrenador (regla estricta).
5. Pulsa **Registrar entrenador** para guardar en MockAPI.

## API utilizada

| Servicio | Uso |
|----------|-----|
| PokéAPI | Catálogo de Pokémon disponibles |
| MockAPI | Persistencia de entrenadores registrados |

### Ejemplo de registro (POST)

```
POST https://TU_PROJECT_ID.mockapi.io/trainers
Content-Type: application/json

{
  "name": "Ash Ketchum",
  "pokemon": "Pikachu,Charizard,Bulbasaur"
}
```

## Estructura del proyecto

```
app/src/main/java/com/pokemon/league/
├── MainActivity.kt              # Pantalla principal
├── data/
│   ├── ApiClient.kt             # Cliente Retrofit
│   ├── api/                     # Interfaces de red
│   ├── model/                   # Modelos de datos
│   └── repository/              # Lógica de datos
└── ui/adapter/
    └── PokemonAdapter.kt        # Lista del catálogo y selección (máx. 6)
```

## Compilar desde terminal

```bash
./gradlew assembleDebug
```

El APK se genera en `app/build/outputs/apk/debug/`.

## Regla de negocio

- **Máximo 6 Pokémon por entrenador**: la UI deshabilita agregar más cuando el equipo está lleno y valida antes de registrar.

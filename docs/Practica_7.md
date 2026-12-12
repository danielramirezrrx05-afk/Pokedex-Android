# Práctica 7 · Interfaces móviles
## Pokédex Nacional con Material 3 y Material You

**Institución** · TESOEM · Ingeniería en Sistemas Computacionales  
**Asignatura** · Diseño y Desarrollo de Interfaces Móviles

## 1. Investigación

La consulta de una Pokédex tiene dos tareas principales. Si el usuario conoce una especie, necesita encontrarla por nombre o número. Si está explorando, necesita reducir un catálogo de más de mil especies a un grupo que pueda revisar. Una ficha contextual permite ver la imagen, los tipos y la descripción y volver a la misma pantalla al tocar fuera de ella.

El manual del profesor resuelve la selección con un Spinner y un adaptador. La búsqueda original recorre coincidencias con cada pulsación del botón. La mejora conserva el control y actualiza sus opciones al escribir o cambiar de generación, con un contador visible antes de abrir la ficha. Para la fuente de datos se conserva WikiDex, que entrega el índice nacional y fichas en español mediante la API de MediaWiki.

Material 3 aporta roles de color, tipografía, contenedores, botones y chips. Material You personaliza esos roles con la paleta que ofrece el sistema Android en dispositivos compatibles. La app conserva el tema DayNight y aplica `DynamicColors` antes de inflar las vistas. Los chips mantienen nombre y contraste mediante pares como `colorTertiaryContainer` y `colorOnTertiaryContainer`.

**Referencias**

- [Práctica 7 y retos del profesor](https://github.com/mokosoft/P_Spinner_pokedex#retos-de-mejora)
- [API de MediaWiki](https://www.mediawiki.org/wiki/API:Main_page/es)
- [Material Components para Android](https://github.com/material-components/material-components-android)
- [WikiDex](https://www.wikidex.net/)

## 2. Arquitectura

| Capa | Componentes | Responsabilidad |
|---|---|---|
| Presentación | `MainActivity`, XML, `PokemonSpinnerAdapter` | Muestra catálogo, filtros, estados y ficha. Actualiza vistas en el hilo principal. |
| Filtrado | `FiltroPokedex` | Calcula la generación por número nacional y combina el criterio regional con nombre o número. |
| Datos remotos | `WikiDexCliente` | Descarga lista, descripción e imagen en segundo plano. Entrega resultados al hilo principal. |
| Datos locales | `CatalogoCache` | Guarda el catálogo válido en JSON interno con marca de tiempo y escritura atómica. |
| Tema | `PokedexApp`, tema DayNight | Activa el color dinámico y resuelve la variante clara u oscura. |

```mermaid
flowchart TD
  A["Activity y vistas XML"] --> B["Filtro de texto y generación"]
  B --> C["Adaptador del Spinner"]
  C --> D["Ficha flotante"]
  E["Cliente WikiDex"] --> F["API de MediaWiki"]
  E --> G["Caché JSON"]
  G --> A
  E --> A
  D --> E
```

Al abrir la app se lee la copia interna en segundo plano. Una copia vigente dura 24 horas. Si vence y hay red, se intenta actualizar mientras el catálogo anterior sigue disponible. El botón de recarga de la barra superior fuerza una nueva consulta. La app valida cobertura, orden y nombres antes de sustituir el JSON. Al fallar la descarga se conserva la copia y se muestra su fecha. Sin una descarga previa, la app muestra el estado de error con reintento. Las imágenes y la descripción de WikiDex se solicitan al abrir la ficha. La cabecera local sigue disponible con el número, el nombre y los tipos.

## 3. Bocetos

Tres vistas describen la secuencia de consulta. La primera agrupa generación y búsqueda, la segunda muestra cómo se acota el Spinner y la tercera presenta la ficha con la acción para abrir la fuente.

![Bocetos del catálogo, Spinner y ficha](Bocetos-Pokedex.png)

## 4. Wireframes

La jerarquía reserva la barra superior para la acción de recarga. El área desplazable incluye filtros, contador, selector y estado. La ficha se superpone al catálogo y se cierra al tocar fuera o usar Atrás.

![Wireframes de la consulta de una especie](Wireframe-Pokedex.png)

## 5. Mockups

La paleta lavanda ilustra los roles de Material 3. En la aplicación los valores reales dependen del tema y del fondo de pantalla. Las tres imágenes de diseño son representaciones del flujo.

![Mockups Material 3 de la Pokédex](Mockup-Pokedex.png)

## 6. Mejoras implementadas

| Reto | Qué se implementó | Cómo comprobarlo |
|---|---|---|
| Interfaz | Barra superior con roles de color, jerarquía de filtros, etiqueta de generación, contador y chips temáticos. | Abrir la ficha de Charmander y comparar sus colores en modo claro y oscuro. Cambiar la paleta del sistema para validar Material You. |
| Spinner y búsqueda | El Spinner de generaciones filtra el de especies. La lista se actualiza al escribir y acepta fragmentos, acentos, puntuación y números con ceros. | Seleccionar Kanto y escribir `char`. El Spinner debe mostrar Charmander, Charmeleon y Charizard. Con `#0025` debe mostrar Pikachu. |
| Caché y actualización | Copia JSON persistente, fecha, caducidad de 24 horas, recarga manual y conservación tras errores de red. | Cargar con Internet, cerrar, apagar la red y abrir. Revisar que el catálogo y la fecha permanezcan. Recuperar la red y pulsar Recargar. |

## 7. Evidencias en el emulador

El proyecto se compiló en Android Studio y se instaló en un Pixel 7 virtual con Android 15 (API 35). Las siguientes capturas corresponden a las pruebas realizadas en el emulador.

### Spinner filtrado en el Pixel 7

El catálogo de WikiDex cargó 1025 especies. Kanto y la consulta char redujeron el Spinner a Charmander, Charmeleon y Charizard.

<img src="capturas/01-spinner-kanto.png" alt="Spinner filtrado en el Pixel 7" width="300">

### Ficha de Charmander

La ficha muestra el número nacional, la imagen, el chip Fuego y la descripción de WikiDex.

<img src="capturas/02-ficha-charmander.png" alt="Ficha de Charmander" width="300">

### Material You con paleta verde

Al cambiar la paleta del sistema, la barra superior y el botón Buscar cambiaron del azul de las figuras anteriores a verde.

<img src="capturas/03-material-you-verde.png" alt="Material You con paleta verde" width="300">

### Copia guardada en modo avión

Sin Internet, la app conservó el catálogo y mostró la fecha de la copia, con hora 10:40 PM según el emulador.

<img src="capturas/04-cache-sin-conexion.png" alt="Copia guardada en modo avión" width="300">

### Búsqueda sin conexión

El filtro devolvió las mismas tres especies a partir de la copia local, con el modo avión todavía activo.

<img src="capturas/05-spinner-sin-conexion.png" alt="Búsqueda sin conexión" width="300">

### Actualización al recuperar la conexión

Tras pulsar Reintentar, la app mostró la actualización de las 10:51 PM y conservó las tres coincidencias del filtro.

<img src="capturas/06-actualizacion-wikidex.png" alt="Actualización al recuperar la conexión" width="300">

## 8. Publicación

El proyecto está preparado para un repositorio público. El archivo `.gitignore` excluye `local.properties`, configuraciones del IDE y resultados compilados. El enlace público se agrega a esta sección después de publicar y verificar el acceso sin sesión.
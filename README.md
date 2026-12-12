# Pokédex Nacional · Práctica 7

Alumno: Josias Daniel Ramirez Rivera

Profesor: Gustavo Moisés Romero González

Materia:Diseño y Desarrollo de Interfaces Móviles 

Aplicación Android desarrollada en Java con vistas XML, Material Design 3 y Material You. Permite consultar la Pokédex Nacional de WikiDex, filtrar especies por generación, nombre o número y abrir sus fichas con imagen, tipos y descripción.

Adaptación académica de la práctica **Spinner con Material Design 3 y Material You**, del profesor Gustavo Moisés Romero González, TESOEM.

## Mejoras implementadas

| Mejora | Implementación |
| --- | --- |
| Interfaz | Barra superior, botones y chips de tipo con Material 3. Los colores se adaptan a la paleta del sistema con Material You. |
| Búsqueda y Spinner | La búsqueda por nombre, fragmento o número se combina con el filtro por generación. El Spinner y el contador se actualizan al cambiar los filtros. |
| Caché y actualización | El catálogo se guarda en un archivo JSON con la fecha de actualización. La app intenta renovarlo después de 24 horas, permite recargarlo manualmente y conserva la última copia válida si falla la conexión. |

## Abrir y ejecutar

1. Abre la carpeta raíz del proyecto en Android Studio con **File → Open**.
2. Instala **Android SDK 37** y selecciona el JDK integrado de Android Studio para Gradle. El proyecto usa **AGP 9.3.3** y **Gradle 9.5.0**.
3. Espera a que termine **Gradle Sync** y ejecuta el módulo **app** en un emulador o dispositivo con **Android 12 (API 31)** o posterior.
4. Usa una conexión a Internet durante la primera carga del catálogo de WikiDex.

Para generar el APK desde PowerShell, ejecuta este comando en la raíz del proyecto.

```powershell
.\gradlew.bat assembleDebug
```

El APK se genera en `app/build/outputs/apk/debug/app-debug.apk`.

## Diseño y documentación

El [informe de la práctica](docs/Practica_7.md) incluye la investigación, la arquitectura, el proceso de diseño y las seis capturas de las pruebas en el emulador.

- [Bocetos-Pokedex.png](docs/Bocetos-Pokedex.png)
- [Wireframe-Pokedex.png](docs/Wireframe-Pokedex.png)
- [Mockup-Pokedex.png](docs/Mockup-Pokedex.png)

## Pruebas en el emulador

El proyecto se probó en un **Pixel 7 con Android 15 (API 35)**. El catálogo cargó **1025 Pokémon** y el filtro **Kanto + `char`** mostró tres especies: Charmander, Charmeleon y Charizard. También se comprobó el cambio de paleta con Material You, la consulta del catálogo en modo avión y la actualización desde WikiDex al recuperar la conexión.

<img src="docs/capturas/01-spinner-kanto.png" alt="Spinner filtrado con las tres coincidencias de Kanto en el Pixel 7" width="300">

## Créditos

- [Proyecto de referencia del profesor](https://github.com/mokosoft/P_Spinner_pokedex).
- Los datos y las fichas provienen de [WikiDex](https://www.wikidex.net/). Sus textos se atribuyen bajo la licencia [CC BY-SA 3.0](https://creativecommons.org/licenses/by-sa/3.0/).

# Proyecto Spring Boot - API Pokedex (1º DAM)

Este es un proyecto muy sencillo, orientado a estudiantes de 1º de DAM (Desarrollo de Aplicaciones Multiplataforma), para entender cómo crear una API REST usando Spring Boot y MySQL.

## Estructura del proyecto
La estructura está dividida usando la Arquitectura por Capas de forma muy clara:

```
src/main/java/com/example/pokedex/
│
├── PokedexApplication.java       // Clase principal que arranca la aplicación
│
├── entity/                       // MODELOS (Entidades)
│   ├── Pokemon.java              // Datos de un Pokemon
│   ├── Tipo.java                 // Datos del Tipo de un Pokemon
│   └── Entrenador.java           // Datos del Entrenador
│
├── repository/                   // REPOSITORIOS (Acceso a Base de Datos)
│   ├── PokemonRepository.java    // Consultas para Pokemon
│   ├── TipoRepository.java       // Consultas para Tipo
│   └── EntrenadorRepository.java // Consultas para Entrenador
│
├── service/                      // SERVICIOS (Lógica de negocio)
│   ├── PokemonService.java       // Lógica de Pokemon
│   ├── TipoService.java          // Lógica de Tipo
│   └── EntrenadorService.java    // Lógica de Entrenador
│
├── controller/                   // CONTROLADORES (Endpoints de la API)
│   ├── PokemonController.java    // Rutas para /api/pokemon
│   ├── TipoController.java       // Rutas para /api/tipos
│   └── EntrenadorController.java // Rutas para /api/entrenadores
│
└── config/                       // CONFIGURACIÓN (Opcional)
    └── DataLoader.java           // Carga de datos de ejemplo al arrancar
```

---

## 1. Instrucciones para ejecutar el proyecto

1. **Base de datos MySQL:**
   Debes tener MySQL instalado y funcionando.
   Abre MySQL (por ejemplo usando phpMyAdmin, DBeaver, o la consola) y ejecuta este comando para crear la base de datos:
   ```sql
   CREATE DATABASE pokedex;
   ```
   *Nota: No hace falta crear las tablas, el `application.properties` con la opción `update` (o `create`) lo hará por ti al arrancar.*

2. **Revisar usuario y contraseña:**
   Comprueba el fichero `src/main/resources/application.properties`. Por defecto está configurado con:
   - Usuario: `root`
   - Contraseña: (vacía)
   *Cámbialo si tu MySQL tiene otra contraseña.*

3. **Arrancar el proyecto:**
   - Desde un IDE (Eclipse, IntelliJ, VS Code): Dale al botón de **Play** o **Run** en el archivo `PokedexApplication.java`.
   - Desde la terminal (si usas Maven): `mvn spring-boot:run`

Al arrancar, el `DataLoader` que he creado insertará automáticamente:
- **2 Pokemon**: Pikachu (Lvl 25), Charizard (Lvl 36)
- **2 Tipos**: Eléctrico, Fuego
- **2 Entrenadores**: Ash (10 años), Brock (15 años)

---

## 2. Endpoints Disponibles y Ejemplos de JSON Body

### A. Para `Pokemon`
- **Obtener todos**: `GET http://localhost:8080/api/pokemon`
- **Obtener uno por ID**: `GET http://localhost:8080/api/pokemon/1`
- **Eliminar por ID**: `DELETE http://localhost:8080/api/pokemon/1`

**Crear un Pokemon (POST http://localhost:8080/api/pokemon)**
```json
{
    "nombre": "Bulbasaur",
    "nivel": 5,
    "habilidad": "Espesura"
}
```

**Actualizar un Pokemon (PUT http://localhost:8080/api/pokemon/1)**
```json
{
    "nombre": "Pikachu",
    "nivel": 50,
    "habilidad": "Electricidad Estática"
}
```

### B. Para `Tipo`
- **Obtener todos**: `GET http://localhost:8080/api/tipos`
- **Obtener uno por ID**: `GET http://localhost:8080/api/tipos/1`
- **Eliminar por ID**: `DELETE http://localhost:8080/api/tipos/1`

**Crear un Tipo (POST http://localhost:8080/api/tipos)**
```json
{
    "nombre": "Agua",
    "descripcion": "Eficaces contra fuego y roca"
}
```

**Actualizar un Tipo (PUT http://localhost:8080/api/tipos/1)**
```json
{
    "nombre": "Eléctrico",
    "descripcion": "Muy rápidos y fuertes contra el tipo volador"
}
```

### C. Para `Entrenador`
- **Obtener todos**: `GET http://localhost:8080/api/entrenadores`
- **Obtener uno por ID**: `GET http://localhost:8080/api/entrenadores/1`
- **Eliminar por ID**: `DELETE http://localhost:8080/api/entrenadores/1`

**Crear un Entrenador (POST http://localhost:8080/api/entrenadores)**
```json
{
    "nombre": "Misty",
    "edad": 10,
    "ciudad": "Ciudad Celeste"
}
```

**Actualizar un Entrenador (PUT http://localhost:8080/api/entrenadores/1)**
```json
{
    "nombre": "Ash Ketchum",
    "edad": 11,
    "ciudad": "Pueblo Paleta"
}
```

---

## 3. Colección Postman

¡Ya tienes tu colección Postman generada en tu carpeta de proyecto!
Archivo: `Pokedex.postman_collection.json`

**¿Cómo importarla a Postman?**
1. Abre Postman.
2. Arriba a la izquierda, haz clic en **"Import"** (Importar).
3. Arrastra y suelta el archivo `Pokedex.postman_collection.json` ahí, o búscalo manualmente.
4. Ya te aparecerá la colección con sus carpetas listas para ser ejecutadas una a una. 😊

---

## 4. Consultas SQL para comprobar datos

Para asegurarte de que todo funciona bien en MySQL o phpMyAdmin, usa estas consultas:

**Ver si se creó la base de datos:**
```sql
SHOW DATABASES;
USE pokedex;
SHOW TABLES;
```

**Consultar los datos insertados:**
```sql
SELECT * FROM pokemon;
SELECT * FROM tipo;
SELECT * FROM entrenador;
```

¡Todo listo! 🚀

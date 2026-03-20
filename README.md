# VideojuegosClient – Cliente Java Swing

Cliente de escritorio para el CRUD de Videojuegos.
Consume la API REST del backend NestJS.

## Estructura MVC

```
src/com/videojuegos/
├── Main.java                          ← punto de entrada
├── model/
│   ├── Videojuego.java                ← entidad
│   └── VideojuegoTableModel.java      ← modelo para JTable
├── view/
│   └── VideojuegosFrame.java          ← interfaz gráfica (JFrame)
├── controller/
│   └── VideojuegoController.java      ← lógica de eventos
└── service/
    └── VideojuegoService.java         ← peticiones HTTP (sin libs externas)
```

## Configuración rápida

1. Abre el proyecto en **NetBeans** (File → Open Project → selecciona esta carpeta).
2. En `src/com/videojuegos/service/VideojuegoService.java` cambia la constante:
   ```java
   private static final String BASE_URL = "http://localhost:3000/videojuegos";
   ```
   por la URL de tu backend desplegado en render.com, por ejemplo:
   ```java
   private static final String BASE_URL = "https://practica-01-eam.onrender.com/videojuegos";
   ```
3. Ejecuta con **Run Project (F6)**.

## Endpoints consumidos

| Botón      | Método | Endpoint               |
|------------|--------|------------------------|
| Guardar    | POST   | /videojuegos           |
| Mostrar    | GET    | /videojuegos           |
| Actualizar | PUT    | /videojuegos/:id       |
| Eliminar   | DELETE | /videojuegos/:id       |

## Requisitos

- JDK 8 o superior
- NetBeans 12 o superior (o cualquier IDE con soporte Ant)
- Backend NestJS corriendo (local o en render.com)

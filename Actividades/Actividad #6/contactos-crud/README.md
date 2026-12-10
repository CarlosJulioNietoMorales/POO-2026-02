# Actividad 6 – Interfaz gráfica y archivos de texto (CRUD)

**Universidad Nacional de Colombia · Programación Orientada a Objetos 2026-2S**
**Docente:** Walter Hugo Arboleda Mazo
**Estudiante:** [Nombre completo] · [Documento] · [correo institucional]

Aplicación de escritorio en **Java Swing** con un formulario y cuatro botones
(**Create, Read, Update, Delete**) que administra una agenda de contactos
guardada en un **archivo de texto** (`data/friendsContact.txt`).
Está basada en la guía
[File Handling in Java with CRUD operations](https://www.geeksforgeeks.org/file-handling-in-java-with-crud-operations/),
pero llevada a una interfaz gráfica y organizada por capas.

## Captura de la aplicación

![Aplicación funcionando](docs/img/01_create.png)

## Funcionalidades

| Botón  | Operación | Qué hace |
|--------|-----------|----------|
| Create | Crear     | Agrega `Nombre!Número` al archivo. Rechaza nombres o teléfonos repetidos. |
| Read   | Leer      | Muestra todos los contactos. Si el campo *Nombre* tiene texto, filtra los que lo contienen. |
| Update | Actualizar| Cambia el teléfono del contacto cuyo nombre se escribió (el nombre es el identificador). |
| Delete | Eliminar  | Elimina el contacto indicado, previa confirmación. |
| Limpiar| —         | Vacía los campos y vuelve a mostrar todos los contactos. |

Al seleccionar una fila de la tabla, sus datos se copian al formulario.

**Validaciones:** nombre obligatorio (máx. 60 caracteres, sin el carácter `!`);
teléfono de 7 a 15 dígitos; sin nombres ni teléfonos duplicados; si el contacto
no existe, Update y Delete muestran un mensaje de error en rojo.

## Formato del archivo

Una línea por contacto, igual que en la guía:

```
Ana Restrepo!3001234567
Carlos Gómez!3109876543
```

Se escribe en **UTF-8**, por lo que se conservan tildes y la ñ.

## Estructura del proyecto

```
contactos-crud/
├── src/contactos/
│   ├── Main.java                              # punto de entrada
│   ├── modelo/Contacto.java                   # entidad
│   ├── persistencia/ContactoRepositorio.java  # interfaz CRUD
│   ├── persistencia/ContactoArchivoRepositorio.java  # implementación con archivo de texto
│   ├── servicio/ContactoServicio.java         # validaciones y lógica
│   ├── servicio/ContactoException.java        # errores mostrables al usuario
│   └── vista/VentanaContactos.java            # formulario Swing
├── data/friendsContact.txt                    # datos de ejemplo
├── docs/                                      # diagramas y capturas
├── ejecutar.sh / ejecutar.bat
└── README.md
```

Las responsabilidades están separadas en capas (vista → servicio → repositorio → archivo):
la ventana no conoce el formato del archivo y el repositorio no conoce la interfaz.

## Cómo ejecutarlo

Requisitos: **JDK 11 o superior**.

**Linux / macOS**
```bash
./ejecutar.sh
```

**Windows**
```bat
ejecutar.bat
```

**Manualmente**
```bash
mkdir out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dfile.encoding=UTF-8 -cp out contactos.Main
```

Opcionalmente se puede indicar otro archivo: `java -cp out contactos.Main ruta/otro.txt`.
Si el archivo no existe, la aplicación lo crea.

## Diagramas

### Casos de uso
![Diagrama de casos de uso](docs/img/diagrama_casos_uso.png)

### Clases
![Diagrama de clases](docs/img/diagrama_clases.png)

Los fuentes están en `docs/diagrama_clases.dot` (Graphviz) y `docs/generar_casos_uso.py` (matplotlib).

## Cambios respecto a la guía de GeeksforGeeks

El código de la guía se tomó como referencia (formato `Nombre!Número`, archivo temporal
`temp.txt` para Update y Delete), pero se corrigieron problemas que aparecen al usarlo tal cual:

- Compara cadenas con `==`; aquí se usa `equalsIgnoreCase` / `equals`.
- Update y Delete usan una variable `inputName` que no está declarada; aquí se usa el nombre recibido.
- `RandomAccessFile.readLine()` no interpreta UTF-8 (rompe tildes y ñ); aquí se usa `java.nio.file.Files` con UTF-8.
- Las líneas vacías o mal formadas lanzaban excepciones; aquí se ignoran.
- Los datos venían por argumentos de consola; aquí se capturan en el formulario gráfico.

## Pruebas realizadas

Se ejecutó la interfaz real y se comprobó el contenido del archivo después de cada operación:
creación, rechazo de nombre/teléfono duplicado, rechazo de `!` y de teléfonos inválidos,
lectura con filtro, actualización, rechazo de contacto inexistente y eliminación
(sin dejar `temp.txt`).

## Autor

[Nombre completo] — [correo] — Universidad Nacional de Colombia, 2026-2S

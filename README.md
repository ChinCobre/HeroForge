# HeroForge

## Métodos de empaquetado

Para el empaquetado de una aplicación de Java Swing tenemos 4 tipos de empaquetado:

| Método | Qué es | Ventajas | Inconvenientes | Cuándo conviene usar cada uno |
|---|---|---|---|---|
| JAR normal | Un JAR de tus clases y en el proyecto hay JARs de tus librerías | Es lo que genera NetBeans y pesa poco | Necesitas Java instalado y las librerías al lado | Conviene cuando aún estás desarrollando el proyecto |
| JAR con dependencias | Un jar con tus clases y las librerías | Ejecutable con un doble clic o en consola con un java -jar | Necesitas tener Java instalado | Conviene cuando necesitas que compañeros tuyos prueben el programa |
| Imagen de la aplicación | Carpeta con un ejecutable, tu JAR y JRE del proyecto | Es portable y no necesita Java | No se instala o desinstala | Conviene cuando quieres hacer pruebas en otros equipos u otros sistemas operativos similares como por ejemplo si es para Windows probar en Windows 10 y 11 |
| Instalador | Un instalador con todo el contenido de la imagen | Permite desinstalar, hacer accesos o tenerlo en el menú | Pesa más que el resto y necesitas un instalador por sistema operativo | Cuando está terminado el proyecto |


## Requisitos mínimos

1. Windows 10 u 11 ya que el instalador no funciona en sistemas operativos como Linux o macOS
2. 100MB, el programa pesa unos 91MB y la base de datos 56KB por lo que los 8 o 9 megas sobrantes permiten añadir distintos elementos a la base de datos
3. Permisos de administrador para poder instalar en la carpeta de "Archivos de programa" de Windows

## Estructura de la imagen del programa
La estructura de la imagen es la siguiente:
```
HeroForge
│
│   HeroForge.exe Ejecutable del programa
│
├───app Contiene la aplicación
│       .jpackage.xml Datos generados al crear la imagen del programa
│       HeroForge-1.0.jar Un JAR conjunto de mis clases y otros JARs utilizados
│       HeroForge.cfg Configuración de la clase principal y el classpath
│
└───runtime Datos de Java recortados que permiten usar el programa sin tener Java instalado
    ├───release  Un TXT que explica la versión de Java y los módulos usados
    ├───bin      Contiene archivos .dll que se necesitan para que Windows ejecute el programa
    ├───conf     Contiene configuraciones del JRE y políticas de seguridad
    ├───legal    Contiene las licencias de Copyright entre otras cosas de los módulos usados
    └───lib      Contiene clases de Java y certificados de seguridad
```
## Qué añade y dónde se encuentran los archivos del programa

A la hora de instalarlo, el programa se va a instalar en los "Archivos de programa" de Windows que habitualmente es C:\Program Files\ con el nombre de "HeroForge". La base de datos está dentro del usuario en una carpeta llamada ".HeroForge" con el nombre de "heroforge.db".
A su vez, el instalador aparte de añadir la estructura explicada antes, añadirá un archivo y un ejecutable que son:
1. unins000.dat que son los datos que necesita el desinstalador para saber qué borrar
2. unins000.exe que es el desinstalador en sí

## Cómo se instala el programa

A la hora de ejecutar el instalador, lo 1º que saltará antes de la propia ventana de instalación es un aviso de Windows diciendo que protegió el pc pidiendo permisos para ejecutar el instalador a lo que lo ejecutaremos igualmente.

Tras eso la 1ª pantalla que veamos del instalador será donde se va a ubicar el programa y lo que pesa justo debajo. 

![instalación 1](capturas/instalador1.png)

Después de decir donde ubicamos el programa indicamos donde se crean los accesos directos.

![instalacion 2](capturas/instalador2.png)

Tras elegir donde van los accesos directos nos preguntará si queremos un acceso directo del programa en el escritorio.

![instalacion 3](capturas/instalador3.png)

Lo siguiente es que nos mostrará lo que hemos indicado durante la instalación. De elegir si instalar,volver para cambiar cualquier elemento declarado anteriormente o cancelar la instalación.

![decisiones](capturas/decisiones.png)

Al darle a instalar, empezará al instalar y al terminar de instalar nos preguntará si queremos ejecutarlo ahora mismo o no

![completado](capturas/completado.png)

## Primer inicio

El 1ª vez que ejecutes el programa, encontrarás una pantalla con personajes y habilidades ya que el primer inicio del programa crea una base de datos con unas muestras de ejemplo de como se ve el programa

![inicio 1](capturas/inicio1.png)

El programa tiene múltiples pantallas:

1. La 1ª pantalla que ves tiene los personajes. Al hacer click en uno de los personajes,en la tabla de abajo salen sus habilidades

![inicio 2](capturas/inicio2.png)

2. Si miras arriba de la tabla de personajes,verás que tienes 3 pestañas que son la de "Personajes" que es donde estamos y luego están inventarios y objetos. En objetos están los diferentes objetos que existen en la base de datos. La tabla tiene colores basados en la rareza del objeto

![inicio 3](capturas/inicio3.png)

3. La pestaña de inventario es una tabla en la que están los inventarios de cada personaje,la cantidad de objetos de ese tipo que tienen y si está equipado o no

![inicio 4](capturas/inicio4.png)

4. Entre las pestañas y las tablas hay una barra de búsqueda que permite buscar por diferentes valores permitiendo buscar en personajes por nombre,en inventario por personaje u objeto y en objetos por nombre o tipo

![filtro 1](capturas/filtro1.png)
![filtro 2](capturas/filtro2.png)
![filtro 3](capturas/filtro3.png)
![filtro 4](capturas/filtro4.png)
![filtro 5](capturas/filtro5.png)

5. Abajo en la ventana salen la cantidad de personajes que hay,los diferentes objetos que hay, cuantas filas hay en el inventario y la cantidad de habilidades que tienen entre todos los personajes

6. Arriba de la las pestañas tenemos los diferentes menús del programa donde:

    1. Archivo tiene 2 opciones que son "Exportar CSV" y "Salir".Exportar CSV permite crear archivos .csv de la tabla de personajes,inventario y objetos y salir cierra el programa
    ![menu 1](capturas/menu1.png)
    ![menu 2](capturas/menu2.png)    
    2. Edición que tiene las opciones de "Nuevo","Editar","Borrar" y "Catálogos". "Nuevo","Editar" y "Borrar se explican más adelante pero "Catálogos" abre una ventana con las tablas de las clases y las rarezas
    ![menu 3](capturas/menu3.png)
    ![menu 4](capturas/menu4.png)
    3. Ver que tiene las opciones para cambiar entre tema claro y oscuro
    ![menu 5](capturas/menu5.png)
    4. Ayuda que tiene la opción de "Acerca de" que permite ver la versión del programa
    ![menu 6](capturas/menu6.png)
    ![menu 7](capturas/menu7.png)
    
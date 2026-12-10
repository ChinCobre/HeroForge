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

A la hora de instalarlo, el programa se va a instalar en los "Archivos de programa" de Windows que habitualmente es `C:\Program Files\` con el nombre de `HeroForge`. La base de datos está dentro del usuario en una carpeta llamada `.HeroForge` con el nombre de `heroforge.db`.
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
    
## añadir,modificar,borrar y copias de seguridad

Para añadir,modificar o borrar,según la tabla/pestaña en la que estes se encontrá en diferente sitio

1. Para añadir:

   1. En las pestañas de personajes,inventario y objetos el añadir se encuentra en "Edición" en la opción de "Nuevo".

      1. Para los personajes los valores que se pueden poner son el nombre,la clase entre las distintas clsaes que hay, un nivel entre el 1 y el 20,estadísticas de fuerza,agilidad e inteligencia que van del 1 al 20 y una imagen para usar de avatar

         ![añadir personaje](capturas/añadir_personaje.png)  

      2. Para los objetos los valores que se pueden poner son su nombre,el tipo de objeto,su rareza,su peso y los bonus de fuerza,agilidad e inteligencia que da

         ![añadir objeto](capturas/añadir_objeto.png)

      3. Para inventario los valores que podemos poner son el personaje,el objeto,la cantidad y si va equipado o no pero los objetos equipados tienen reglas. En caso de ser un arma o armadura,no se podrá equipar si tiene ya una puesta. Habría que modificar la equipada para desmarcar que está equipada y ahora si añadir o modificar el inventario nuevo

         ![añadir inventario](capturas/añadir_inventario.png)

         ![error inventario](capturas/error_inventario.png.png)

   2. En las tablas de clases y rarezas que están en "Catálogos" hay que darles al botón de añadir que tienen cada uno debajo de su tabla para escribir el nombre de la clase o rareza nueva. Las rarezas distintas a las predefinidas salen con un color rojizo en los objetos

      ![añadir clase](capturas/añadir_clase.png)

      ![añadir rareza](capturas/añadir_rareza.png)
      
      ![color](capturas/color.png)

   3. Para añadir habilidades a un personaje hay que hacer click en un personaje y luego darle al botón de añadir que hay debajo de la tabla de habilidades o hacer click derecho sobre un personaje y sale un. Para las habilidades podemos poner su nombre,nivel y descripción pero un personajes no puede llevar más habilidades que nivel tiene o llevar habilidades con el mismo nombre

      ![añadir habilidad](capturas/añadir_habilidad.png)

      ![error habilidad](capturas/error_habilidad.png)

2. Para editar:

   1. En las pestañas de personajes,inventario y objetos el añadir se encuentra en "Edición" en la opción de "Editar". Antes de darle a editar hay que hacer click en uno de los personajes,inventarios u objetos que hay y abre una ventana igual a la de "Nuevo" de cada uno de ellos pero con los datos rellenos basados en el parámetro al que han hecho click.

      ![editar personaje 1](capturas/editar_persoanje1.png)

      ![editar personaje 2](capturas/editar_personaje2.png)

      ![editar objeto 1](capturas/editar_objeto1.png)

      ![editar objeto 2](capturas/editar_objeto2.png)

      ![editar inventario 1](capturas/editar_inventario1.png)

      ![editar inventario 2](capturas/editar_inventario2.png)

   2. Las clases y rarezas tienen debajo suyo un botón de renombrar que necesitan antes haber hecho click en una clase o rareza y al darle salta la misma ventana que para añadir pero ya rellena donde podemos renombre la clase o rareza y guardar

   3. Para modificar una habilidad necesitamos hacer click en ella y darle al botón de "Editar" que hay debajo de la tabla o hacer click derecho en la habilidad y darle a "Editar". Al hacerlo sale la misma ventana que para "Añadir" pero con los datos rellenos y al guardar modifica los parámetros de la habilidad

         ![editar habilidad 1](capturas/editar_habilidad1.png)

         ![editar habilidad 2](capturas/editar_habilidad2.png)

3. Para borrar:

   1. Podemos hacer click derecho sobre un personaje,inventario y objeto y hacer click en el personaje y luego ir a "Edición" y darle a "Eliminar" al darle salta un aviso sobre si quieres borrarlo. Al tratar de eliminar, si no has seleccionado nada saltará un aviso que indica que primero. Borrar un personaje u objeto hace que salga la línea de inventario como "sin personaje" o "sin objeto" pero el inventario se mantiene

      ![aviso de borrar](capturas/aviso_borrar.png)

      ![aviso selecciona](capturas/aviso_selecciona.png)

      ![causas de borrar](capturas/causas_borrar.png)

   2. Para borrar una clase o rareza hay un botón debajo de sus tablas donde pone "Borrar",saltará un aviso de que selecciones primero si no has seleccionado nada y si una clase o rareza esta en uso no dejará borrarla

      ![aviso en uso](capturas/aviso_en_uso.png)

   3. Las habilidades no hay problema en borrarlas, haz click derecho en una o haz click en ella y luego le das al botón de "Quitar" que hay debajo y se quitan. Salta aviso de que selecciones una habilidad en caso de que no hayas seleccionado una

4. Las copias de seguridad si bien puedes hacer csv de personajes,objetos e inventarios, no hay formas de importarlas en el programa en si y tampoco hay forma dentro del programa de hacer csv de otras tablas como puede ser la rareza o la clase así que una copia completa de la base de datos sería irse al archivo del ordenador donde está la base datos que es `C:\Users\Usuario\.HeroForge donde está el archivo` donde está el archivo `heroforge.db`

   ![base de datos](capturas/base_de_datos.png)

## Empezar de 0

En caso de borrar todos los datos y tener que empezar de 0 hay que llevar un orden a la hora de añadir los datos:

   1. Hay que añadir las clases y rarezas. El orden entre las clases y las rarezas va al gusto

   2. Hay que añadir los personajes y objetos. Los personajes necesitan la clase y los objetos la rareza por eso no se pueden añadir antes. El orden entre ambas es al gusto

   3. Hay que añadir los inventarios y habilidades. Las habilidades necesitan al personaje y los inventarios necesitan tanto los personajes como los objetos. El orden es al gusto

## Desinstalar

Para desinstalar el programa, hay que ir a donde tengamos instalado el programa que habitualmente será `C:\Program Files\HeroForge`. En el esta el ejecutable `unins000.exe` que permite desinstalar el programa al ejecutarlo. Al tratar de ejecutarlo saltará un aviso de Windows y al darle a "si" saltará la ventana para desinstalar el programa en la que da la opción de "Sí" para desinstalar o "No" para dejarlo. Al darle a "Sí",borra todo el programa excepto el archivo de la base de datos que hay que borrarlo a mano

   ![desisntalar](capturas/desinstalar.png)
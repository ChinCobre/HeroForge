/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
/**
 *
 * @author Usuario
 */
public class DatabaseManager {
    
    private static final String RUTA = System.getProperty("user.home") + "/.HeroForge/heroforge.db";
    private static final String DB_URL = "jdbc:sqlite:" + RUTA;
    
    
    private static final String DATOS = """
        INSERT INTO clase(nombre) VALUES ('Guerrero'), ('Mago'), ('Picaro'), ('Clerigo');

        INSERT INTO rareza(nombre) VALUES ('Comun'), ('Rara'), ('Epica'), ('Legendaria');

        INSERT INTO personaje(nombre, clase_id, nivel, fuerza, agilidad, inteligencia, avatar) VALUES
          ('Antonio Fuerte',   (SELECT id FROM clase WHERE nombre='Guerrero'), 8, 18, 10,  6, NULL),
          ('Paco Chispas',     (SELECT id FROM clase WHERE nombre='Mago'),     7,  6,  9, 19, NULL),
          ('Bebe Elfo',        (SELECT id FROM clase WHERE nombre='Picaro'),   6,  9, 18, 11, NULL),
          ('Manolo Bendiciones',(SELECT id FROM clase WHERE nombre='Clerigo'), 5, 10,  8, 15, NULL),
          ('Pepe Dinamita',    (SELECT id FROM clase WHERE nombre='Guerrero'), 12, 20, 8,  7, NULL),
          ('Kevin el Sigiloso',(SELECT id FROM clase WHERE nombre='Picaro'),   4,  7, 16, 12, NULL);

        INSERT INTO objeto(nombre, tipo, rareza_id, peso, bonus_fuerza, bonus_agilidad, bonus_inteligencia) VALUES
          ('Espada pocha',       'Arma',     (SELECT id FROM rareza WHERE nombre='Comun'),      3.0, 1, 0, 0),
          ('Espada del Mercadona','Arma',    (SELECT id FROM rareza WHERE nombre='Epica'),      4.0, 3, 1, 0),
          ('Baston rancio',      'Arma',     (SELECT id FROM rareza WHERE nombre='Comun'),      2.0, 0, 0, 1),
          ('Palo de mago cutre', 'Arma',     (SELECT id FROM rareza WHERE nombre='Rara'),       2.5, 0, 0, 3),
          ('Cuchillo de untar',  'Arma',     (SELECT id FROM rareza WHERE nombre='Rara'),       1.0, 0, 3, 0),
          ('Piedra rompecaras',  'Arma',     (SELECT id FROM rareza WHERE nombre='Legendaria'), 8.0, 5, 0, 0),
          ('Guantes cosidos',    'Armadura', (SELECT id FROM rareza WHERE nombre='Comun'),      6.0, 0, 1, 0),
          ('Chaleco del chino',  'Armadura', (SELECT id FROM rareza WHERE nombre='Rara'),      12.0, 2, 0, 0),
          ('Sabana magica',      'Armadura', (SELECT id FROM rareza WHERE nombre='Epica'),      2.0, 0, 0, 2),
          ('Monster blanca',     'Pocion',   (SELECT id FROM rareza WHERE nombre='Legendaria'),      0.5, 0, 0, 0),
          ('Red Bull de marca blanca','Pocion',(SELECT id FROM rareza WHERE nombre='Rara'),    0.5, 0, 2, 0),
          ('Amuleto del chino',  'Amuleto',  (SELECT id FROM rareza WHERE nombre='Legendaria'), 0.3, 2, 2, 2);

        INSERT INTO inventario(personaje_id, objeto_id, cantidad, equipado) VALUES
          ((SELECT id FROM personaje WHERE nombre='Antonio Fuerte'),    (SELECT id FROM objeto WHERE nombre='Espada del Mercadona'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Antonio Fuerte'),    (SELECT id FROM objeto WHERE nombre='Chaleco del chino'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Antonio Fuerte'),    (SELECT id FROM objeto WHERE nombre='Monster blanca'), 3, 0),
          ((SELECT id FROM personaje WHERE nombre='Antonio Fuerte'),    (SELECT id FROM objeto WHERE nombre='Amuleto del chino'), 1, 0),
          ((SELECT id FROM personaje WHERE nombre='Paco Chispas'),       (SELECT id FROM objeto WHERE nombre='Palo de mago cutre'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Paco Chispas'),       (SELECT id FROM objeto WHERE nombre='Sabana magica'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Paco Chispas'),       (SELECT id FROM objeto WHERE nombre='Monster blanca'), 2, 0),
          ((SELECT id FROM personaje WHERE nombre='Bebe Elfo'),          (SELECT id FROM objeto WHERE nombre='Cuchillo de untar'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Bebe Elfo'),          (SELECT id FROM objeto WHERE nombre='Guantes cosidos'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Bebe Elfo'),          (SELECT id FROM objeto WHERE nombre='Red Bull de marca blanca'), 2, 0),
          ((SELECT id FROM personaje WHERE nombre='Manolo Bendiciones'), (SELECT id FROM objeto WHERE nombre='Baston rancio'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Manolo Bendiciones'), (SELECT id FROM objeto WHERE nombre='Monster blanca'), 4, 0),
          ((SELECT id FROM personaje WHERE nombre='Pepe Dinamita'),     (SELECT id FROM objeto WHERE nombre='Piedra rompecaras'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Pepe Dinamita'),     (SELECT id FROM objeto WHERE nombre='Guantes cosidos'), 1, 1),
          ((SELECT id FROM personaje WHERE nombre='Kevin el Sigiloso'), (SELECT id FROM objeto WHERE nombre='Espada pocha'), 1, 1);

        INSERT INTO habilidad(personaje_id, nombre, nivel, descripcion) VALUES
          ((SELECT id FROM personaje WHERE nombre='Antonio Fuerte'), 'Hostia limpia',       3, 'Da una bofetada que manda al enemigo a Cuenca'),
          ((SELECT id FROM personaje WHERE nombre='Antonio Fuerte'), 'Grito de cuñado',     2, 'Grita tan fuerte que asusta a los enemigos'),
          ((SELECT id FROM personaje WHERE nombre='Antonio Fuerte'), 'Espalda de albañil',  2, 'Reduce el daño porque está hecho de hormigon'),
          ((SELECT id FROM personaje WHERE nombre='Antonio Fuerte'), 'Carrera del Mercadona',1,'Corre como si estuvieran a punto de cerrar el mercadona'),
          ((SELECT id FROM personaje WHERE nombre='Paco Chispas'), 'Bola de fuego cutre',  4, 'Lanza una bola de fuego que huele a quemado'),
          ((SELECT id FROM personaje WHERE nombre='Paco Chispas'), 'Escudo de papel albal',3, 'Se protege con papel de aluminio'),
          ((SELECT id FROM personaje WHERE nombre='Paco Chispas'), 'Congelar al primo',   2, 'Deja al enemigo como un frigopie'),
          ((SELECT id FROM personaje WHERE nombre='Bebe Elfo'), 'Puñalada trapera',        4, 'Ataca por detras como un autentico cobarde'),
          ((SELECT id FROM personaje WHERE nombre='Bebe Elfo'), 'Me hago el muerto',       3, 'Esquiva el ataque haciendose el cadaver'),
          ((SELECT id FROM personaje WHERE nombre='Bebe Elfo'), 'Abrir puertas a patadas',2, 'Abre cualquier cerradura a base de golpes'),
          ((SELECT id FROM personaje WHERE nombre='Manolo Bendiciones'), 'Rezar por si acaso',3, 'Cura a un aliado rezando tres avemaria'),
          ((SELECT id FROM personaje WHERE nombre='Manolo Bendiciones'), 'Agua bendita del chino',2, 'Mejora la suerte del grupo con agua sospechosa'),
          ((SELECT id FROM personaje WHERE nombre='Pepe Dinamita'), 'La lavadora',        5, 'Gira sobre si mismo muy rapido'),
          ((SELECT id FROM personaje WHERE nombre='Pepe Dinamita'), 'No me toques porfa',3, 'Obliga a los enemigos a atacarlo por pesado'),
          ((SELECT id FROM personaje WHERE nombre='Pepe Dinamita'), 'Barriga cervecera',  4, 'Aguanta los golpes gracias a su volumen abdominal'),
          ((SELECT id FROM personaje WHERE nombre='Pepe Dinamita'), 'Escudazo en la cara',2, 'Empuja al enemigo con el escudo'),
          ((SELECT id FROM personaje WHERE nombre='Kevin el Sigiloso'), 'Cuchillos del chino',2, 'Lanza cuchillos de dudosa calidad a distancia');
        """;
    
    
        public static Connection getConnection() throws SQLException {
        Connection con = DriverManager.getConnection(DB_URL);

        try (Statement stmt = con.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        }

        return con;
    }
        
        
            public static void inicializar() {
                new java.io.File(RUTA).getParentFile().mkdirs();
                    String sql = """
            PRAGMA foreign_keys = ON;
            CREATE TABLE IF NOT EXISTS clase (
              id      INTEGER PRIMARY KEY AUTOINCREMENT,
              nombre  TEXT    NOT NULL UNIQUE
            );
            
            CREATE TABLE IF NOT EXISTS rareza (
              id      INTEGER PRIMARY KEY AUTOINCREMENT,
              nombre  TEXT    NOT NULL UNIQUE
            );
            
            CREATE TABLE IF NOT EXISTS personaje (
              id            INTEGER PRIMARY KEY AUTOINCREMENT,
              nombre        TEXT    NOT NULL UNIQUE,
              clase_id      INTEGER NOT NULL REFERENCES clase(id) ON DELETE RESTRICT,
              nivel         INTEGER NOT NULL CHECK (nivel BETWEEN 1 AND 20),
              fuerza        INTEGER NOT NULL CHECK (fuerza BETWEEN 1 AND 20),
              agilidad      INTEGER NOT NULL CHECK (agilidad BETWEEN 1 AND 20),
              inteligencia  INTEGER NOT NULL CHECK (inteligencia BETWEEN 1 AND 20),
              avatar        TEXT
            );
            
            CREATE TABLE IF NOT EXISTS objeto (
              id                  INTEGER PRIMARY KEY AUTOINCREMENT,
              nombre              TEXT    NOT NULL UNIQUE,
              tipo                TEXT    NOT NULL CHECK (tipo IN ('Arma','Armadura','Pocion','Amuleto')),
              rareza_id           INTEGER NOT NULL REFERENCES rareza(id) ON DELETE RESTRICT,
              peso                REAL    NOT NULL CHECK (peso >= 0),
              bonus_fuerza        INTEGER NOT NULL DEFAULT 0,
              bonus_agilidad      INTEGER NOT NULL DEFAULT 0,
              bonus_inteligencia  INTEGER NOT NULL DEFAULT 0
            );
            
            CREATE TABLE IF NOT EXISTS inventario (
              id            INTEGER PRIMARY KEY AUTOINCREMENT,
              personaje_id  INTEGER NOT NULL REFERENCES personaje(id) ON DELETE CASCADE,
              objeto_id     INTEGER NOT NULL REFERENCES objeto(id) ON DELETE CASCADE,
              cantidad      INTEGER NOT NULL CHECK (cantidad >= 1),
              equipado      INTEGER NOT NULL DEFAULT 0 CHECK (equipado IN (0,1)),
              UNIQUE (personaje_id, objeto_id)
            );
            
            CREATE TABLE IF NOT EXISTS habilidad (
              id            INTEGER PRIMARY KEY AUTOINCREMENT,
              personaje_id  INTEGER NOT NULL REFERENCES personaje(id) ON DELETE CASCADE,
              nombre        TEXT    NOT NULL,
              nivel         INTEGER NOT NULL CHECK (nivel BETWEEN 1 AND 5),
              descripcion   TEXT,
              UNIQUE (personaje_id, nombre)
            );
            """;
        try (Connection conn = getConnection(); 
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            
            ejecutar(stmt, sql);
            
             if (tablaVacia(stmt, "clase")) {
                ejecutar(stmt, DATOS);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al inicializar BD: " + e.getMessage());
        }
        

    }
            
        private static void ejecutar(Statement stmt, String script) throws SQLException {
        for (String sentencia : script.split(";")) {
            if (!sentencia.isBlank()) {
                stmt.execute(sentencia.trim());
            }
        }
    }
            
        private static boolean tablaVacia(Statement stmt, String tabla) throws SQLException {
        try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM " + tabla)) {
            return rs.next() && rs.getInt(1) == 0;
        }
}
}

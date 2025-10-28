package org.example;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class Main {
    private static String URL;
    private static String USER;
    private static String PASSWORD;
    public static void main(String[] args) {

        loadDatabaseProperties();

        try (Connection conn = DriverManager.getConnection(URL,USER,PASSWORD)) {

            //mostrarEstudiantesPorCasa(conn, "Gryffindor");

            //crearProfesorYAsignatura(conn, "Albus", "Dumblendore", "Arte Muggle");

            funcionMatricularEstudiante(conn,new Estudiante("Javier", "Andreida", 4, new Date(2007-03-23)));

            //procedimientoMatricularEstudiante(conn, new Estudiante("Theo", "Blackthorn", 3, new Date(2008-10-11)));

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // 1. Transacción - Crear Profesor y una nueva Asignatura
    public static void crearProfesorYAsignatura(Connection conn, String nombre, String apellido, String asignatura) {
        try {
            conn.setAutoCommit(false);

            String sqlInsertProfesor = "INSERT INTO profesor (nombre, apellido) VALUES (?, ?)";
            PreparedStatement pstmtInsertarProfesor = conn.prepareStatement(sqlInsertProfesor);
            pstmtInsertarProfesor.setString(1, nombre);
            pstmtInsertarProfesor.setString(2, apellido);

            String slqInsertAsignatura = "INSERT INTO asignatura (nombre_asignatura) VALUES (?)";
            PreparedStatement pstmtInsertarAsignatura = conn.prepareStatement(slqInsertAsignatura);
            pstmtInsertarAsignatura.setString(1, asignatura);

            int filasAfectadasProfesor = pstmtInsertarProfesor.executeUpdate();

            int filasAfectadasAsignatura = pstmtInsertarAsignatura.executeUpdate();

            if (filasAfectadasProfesor == 1 && filasAfectadasAsignatura == 1) {
                conn.commit();
                System.out.println("Profesor y asignatura añadidas con exito");
            } else {
                throw new SQLException("Error al insertar profesor o asignatura");
            }
        } catch (SQLException e) {
            try {
                conn.rollback();
                System.err.println("Error al añadir datos. Haciendo RollBack");
            } catch (SQLException ex) {
                System.err.println("Error al hacer RollBack: " + ex.getMessage());
            }
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Error al restaurar el autoCommit: " + e.getMessage());
            }
        }
    }

    // 2. Función - Matricular Estudiante
    public static Estudiante funcionMatricularEstudiante (Connection conn, Estudiante est) {
        Estudiante estudiante = new Estudiante();
        String sql = "SELECT matricular_estudiante(?,?,?,?)";
        try (PreparedStatement pstmtMatricularEstudiante = conn.prepareStatement(sql)) {
            pstmtMatricularEstudiante.setString(1, est.getNombre());
            pstmtMatricularEstudiante.setString(2, est.getApellido());
            pstmtMatricularEstudiante.setDate(3,(Date) est.getFecha_nac());
            pstmtMatricularEstudiante.setInt(4, est.getCurso());

            try (ResultSet rs = pstmtMatricularEstudiante.executeQuery()) {
                if (rs.next()) {
                    estudiante.setNombre(rs.getString(2));
                    estudiante.setApellido(rs.getString(3));
                    estudiante.setCasa(rs.getString(4));
                    estudiante.setMascota(rs.getString(5));;
                    System.out.println(estudiante);


                }

            } catch (Exception i) {
                System.err.println(i.getMessage());
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return estudiante;
    }

    // 3. Procedimiento - Matricular Estudiante
    public static void procedimientoMatricularEstudiante (Connection conn, Estudiante est) {
        String sql = "CALL crear_estudiante(?,?,?,?)";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setString(1, est.getNombre());
            cstmt.setString(2, est.getApellido());
            cstmt.setDate(3,(Date) (est.getFecha_nac()));
            cstmt.setInt(4, est.getCurso());

            cstmt.execute();
            System.out.println("Procedimiento al matricula con exito");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private static void loadDatabaseProperties() {
        Properties properties = new Properties();
        try (InputStream input = Main.class.getClassLoader().getResourceAsStream("db.properties")) {
            properties.load(input);
            URL = properties.getProperty("db.url");
            USER = properties.getProperty("db.user");
            PASSWORD = properties.getProperty("db.password");

            if (URL == null || USER == null || PASSWORD == null) {
                throw new SQLException("Error: propiedades de conexión no válidas.");
            }
        } catch (IOException ex) {
            System.err.println("Error al cargar el archivo de propiedades: " + ex.getMessage());
        } catch (SQLException ex) {
            System.err.println(ex.getMessage());
        }
    }

    // 1. Consulta de estudiantes por casa
    public static void mostrarEstudiantesPorCasa(Connection conn, String casa) {
        try {
            String sql = "SELECT * FROM estudiante as e JOIN Casa as c on e.id_casa = c.id_casa WHERE c.nombre_casa = ?";

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, casa);

            ResultSet rs = pstmt.executeQuery();
            System.out.println("Ejecutando consulta segura: " + sql);

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_estudiante") +
                        " - Nombre: " + rs.getString("nombre") +
                        " - Apellido: " + rs.getString("apellido") +
                        " - ID Casa: " + rs.getInt("id_casa") +
                        " - Año Curso " + rs.getInt("anyo_curso") +
                        " - Fecha_nacimiento: " + rs.getDate("fecha_nacimiento"));
            }

            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Error al ejecutar la consulta: " + e.getMessage());
        }
    }
}
package org.lapaloma.examen.aaee.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.lapaloma.examen.aaee.dao.ICocheDAO;
import org.lapaloma.examen.aaee.vo.Coche;
import org.springframework.stereotype.Repository;

@Repository
public class CocheDaoJDBC implements ICocheDAO {

    private final DataSource dataSource;

    public CocheDaoJDBC(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Coche> obtenerCochesPorMarca(String marca) {
        List<Coche> lista = new ArrayList<>();

        String sqlConsultaTodosCoches = "SELECT identificador, marca, modelo, cilindrada FROM T_COCHE";
        String sqlConsultaCochesPorMarca = "SELECT identificador, marca, modelo, cilindrada FROM T_COCHE WHERE LOWER(marca) = LOWER(?)";

        try (Connection conexion = dataSource.getConnection();
                PreparedStatement ps = (marca == null || marca.isBlank()) ? conexion.prepareStatement(sqlConsultaTodosCoches)
                        : conexion.prepareStatement(sqlConsultaCochesPorMarca);) {

            if (marca != null && !marca.isBlank()) {
                ps.setString(1, marca);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Coche c = new Coche();
                    c.setId(rs.getInt("identificador"));
                    c.setMarca(rs.getString("marca"));
                    c.setModelo(rs.getString("modelo"));
                    c.setCilindrada(rs.getInt("cilindrada"));
                    lista.add(c);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public Coche crearCoche(Coche coche) {
        String insertSQL = "INSERT INTO T_COCHE (marca, modelo, cilindrada) VALUES (?, ?, ?)";

        try (Connection conexion = dataSource.getConnection();
                PreparedStatement ps = conexion.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS);) {

            ps.setString(1, coche.getMarca());
            ps.setString(2, coche.getModelo());
            ps.setInt(3, coche.getCilindrada());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se insertó el coche");
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    coche.setId(keys.getInt(1));
                }
            }

            return coche;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear coche", e);
        }
    }

}

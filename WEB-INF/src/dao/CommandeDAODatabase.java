package src.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import src.dto.CommandeDTO;
import src.service.DS;

public class CommandeDAODatabase implements DAOCommande{

    @Override
    public List<CommandeDTO> findAll() {
        List<CommandeDTO> list = new ArrayList<CommandeDTO>();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM commande");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CommandeDTO(rs.getInt("id"), rs.getString("nom"), null, null));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public CommandeDTO findById(Integer id) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM commande WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new CommandeDTO(rs.getInt("id"), rs.getString("nom"), null, null);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Boolean save(CommandeDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("INSERT INTO commande (id, name) VALUES (?, ?)");
            ps.setInt(1, item.getId());
            ps.setString(2, item.getNom());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
}

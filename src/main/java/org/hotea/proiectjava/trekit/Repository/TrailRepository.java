package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.DTO.ImageDB;
import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Repository pentru trail
 */
public class TrailRepository {
    /**
     * Returneaza lista cu toate traseele disponibile
     *
     * @return
     */
    public List<Trail> getAllTrails() {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT t.trail_id,t.name,t.length,t.average_duration,r.region_id,r.name,d.difficulty_id,d.name FROM trails t INNER JOIN regions r on t.region_id = r.region_id INNER JOIN difficulty d on t.difficulty_id = d.difficulty_id";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            return getTrails(connection, preparedStatement, resultSet);

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza un traseu dupa id
     *
     * @param id
     * @return
     */
    public Trail getTrailById(int id) {
        Connection connection = Database.connectToDatabase();
        String sql = "SELECT t.trail_id,t.name,t.length,t.average_duration,r.region_id,r.name,d.difficulty_id,d.name FROM trails t  INNER JOIN regions r on t.region_id = r.region_id INNER JOIN difficulty d on t.difficulty_id = d.difficulty_id WHERE t.trail_id = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            Trail trail = null;
            while (resultSet.next()) {
                trail = constructTrail(resultSet);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return trail;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;


    }

    /**
     * Inserarea unui trail in baza de date
     *
     * @param trail
     */
    public int insertTrail(Trail trail) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "INSERT INTO trails (name,length,region_id,difficulty_id,average_duration) VALUES (?,?,?,?,?) RETURNING trail_id";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, trail.getName());
            preparedStatement.setDouble(2, trail.getLength());
            preparedStatement.setInt(3, trail.getRegion().getRegionId());
            preparedStatement.setInt(4, trail.getDiffculty().getId());
            preparedStatement.setInt(5, trail.getDuration());
            ResultSet rs = preparedStatement.executeQuery();
            int generatedId = 0;
            if (rs.next()) {
                generatedId = rs.getInt("trail_id");
            }
            rs.close();
            preparedStatement.close();
            connection.close();
            return generatedId;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return 0;
    }

    /**
     * Salveaza un traseu deja existent cu datele actualizate
     *
     * @param trail
     */
    public void editTrail(Trail trail) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "UPDATE trails SET name = ?,length = ?,region_id = ?,difficulty_id = ?,average_duration = ? WHERE trail_id = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, trail.getName());
            preparedStatement.setDouble(2, trail.getLength());
            preparedStatement.setInt(3, trail.getRegion().getRegionId());
            preparedStatement.setInt(4, trail.getDiffculty().getId());
            preparedStatement.setInt(5, trail.getDuration());
            preparedStatement.setInt(6, trail.getId());
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Stergerea unui trail din baza de date
     *
     * @param trailId
     */
    public void deleteTrail(int trailId) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "DELETE FROM trails where trail_id= ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, trailId);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Metoda pentru creearea unui trail din resultSet
     *
     * @param resultSet
     * @return trail
     */
    public Trail constructTrail(ResultSet resultSet) {
        try {
            int id = resultSet.getInt(1);
            String name = resultSet.getString(2);
            double length = resultSet.getDouble(3);
            int duration = resultSet.getInt(4);
            int regionId = resultSet.getInt(5);
            String regionName = resultSet.getString(6);
            int difficultyId = resultSet.getInt(7);
            String difficulty = resultSet.getString(8);
            Trail trail = new Trail(id, name, length, duration, new Region(regionId, regionName), new Difficulty(difficultyId, difficulty));
            return trail;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza un map cu numele traseului si cate hike uri ii apartin
     *
     * @return
     */
    public HashMap<String, Integer> getHikesPerTrail() {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT t.name, COUNT(DISTINCT h.hike_id) AS hike_count " +
                    "FROM trails t " +
                    "LEFT JOIN hikes h ON t.trail_id = h.trail_id " +
                    "GROUP BY t.trail_id, t.name " +
                    "ORDER BY hike_count DESC";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            HashMap<String, Integer> hikesPerTrail = new HashMap<>();
            while (resultSet.next()) {
                String trailName = resultSet.getString("name"); // Mai clar cu nume
                int hikeCount = resultSet.getInt("hike_count");
                hikesPerTrail.put(trailName, hikeCount);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

            return hikesPerTrail;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Verifica daca un trail are drumetii pentru userul curent logat
     * @param trailID id ul trailului
     * @return
     */
    public boolean checkUserExploredTrail(int trailID) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT hike_id from hikes WHERE trail_id = ? AND user_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, trailID);
            preparedStatement.setInt(2, App.getContext().getCurrentUser().getId());

            ResultSet resultSet = preparedStatement.executeQuery();
            boolean exploredTrail = false;
            if (resultSet.next()) {
                if (resultSet.getInt(1) != 0)
                    exploredTrail = true;
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();

            return exploredTrail;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return false;
    }

    /**
     * Returneaza lista cailor tuturor imaginilor aferente traseelor
     *
     * @return
     */
    public List<ImageDB> getAllTrailImages() {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT * FROM trail_images";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            List<ImageDB> imageDBS = new ArrayList<>();

            while (rs.next()) {
                String path = rs.getString("path");
                int id = rs.getInt("trail_id");

                imageDBS.add(new ImageDB(path, id));
            }
            preparedStatement.close();
            connection.close();
            return imageDBS;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza lista de cai ale imaginilor aferente unui traseu
     *
     * @param trailId - id ul traseului
     * @return
     */
    public List<ImageDB> getTrailImages(int trailId) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT * FROM trail_images WHERE trail_id=?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, trailId);
            ResultSet rs = preparedStatement.executeQuery();

            List<ImageDB> imageDBS = new ArrayList<>();

            while (rs.next()) {
                String path = rs.getString("path");
                int id = rs.getInt("trail_id");

                imageDBS.add(new ImageDB(path, id));
            }
            preparedStatement.close();
            connection.close();
            return imageDBS;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza toate regiunile, doar numele locatiei
     *
     * @return
     */
    public List<String> getTrailsLocation() {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT DISTINCT name FROM regions";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            List<String> trailRegions = new ArrayList<>();

            while (rs.next()) {
                trailRegions.add(rs.getString(1));
            }
            preparedStatement.close();
            connection.close();
            return trailRegions;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza o lista de regiuni aferente traseelor
     *
     * @return
     */
    public List<Region> getTrailRegions() {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT * from regions";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Region> regions = new ArrayList<>();
            while (resultSet.next()) {
                regions.add(new Region(resultSet.getInt(1), resultSet.getString(2)));
            }
            return regions;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza traseele aferente unei regiuni
     *
     * @param location - locatia traseului
     * @return
     */
    public List<Trail> getTrailsByLocation(String location) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT t.trail_id,t.name,t.length,t.average_duration,r.region_id,r.name,d.difficulty_id,d.name FROM trails t INNER JOIN regions r on t.region_id = r.region_id INNER JOIN difficulty d on t.difficulty_id = d.difficulty_id WHERE r.name =  ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, location);
            ResultSet resultSet = preparedStatement.executeQuery();
            return getTrails(connection, preparedStatement, resultSet);

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza traseele care au lungimea intre 2 parametrii
     *
     * @param distance1 - primul parametru
     * @param distance2 - al doilea parametru
     * @return
     */
    public List<Trail> getTrailsByDistance(int distance1, int distance2) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT t.trail_id,t.name,t.length,t.average_duration,r.region_id,r.name,d.difficulty_id,d.name FROM trails t INNER JOIN regions r on t.region_id = r.region_id INNER JOIN difficulty d on t.difficulty_id = d.difficulty_id WHERE t.length >= ? and t.length <= ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, distance1);
            preparedStatement.setInt(2, distance2);
            ResultSet resultSet = preparedStatement.executeQuery();
            return getTrails(connection, preparedStatement, resultSet);

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Metoda helper pentru returnarea listei de trasee
     *
     * @param connection
     * @param preparedStatement
     * @param resultSet
     * @return
     * @throws SQLException
     */
    public List<Trail> getTrails(Connection connection, PreparedStatement preparedStatement, ResultSet resultSet) throws SQLException {
        List<Trail> allTrails = new ArrayList<>();
        while (resultSet.next()) {
            Trail trail = constructTrail(resultSet);
            allTrails.add(trail);

        }
        resultSet.close();
        preparedStatement.close();
        connection.close();
        return allTrails;
    }

    /**
     * Creaza o regiune noua
     *
     * @param region
     * @return
     */
    public int createRegion(String region) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "INSERT INTO regions (name) VALUES (?) RETURNING region_id";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, region);
            ResultSet rs = preparedStatement.executeQuery();
            int generatedRegionId = 0;
            if (rs.next()) {
                generatedRegionId = rs.getInt("region_id");
            }
            rs.close();
            preparedStatement.close();
            connection.close();
            return generatedRegionId;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return 0;
    }
}

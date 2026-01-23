package org.hotea.proiectjava.trekit.Repository;

import javafx.scene.image.Image;
import org.hotea.proiectjava.trekit.DTO.Trail_ImageDTO;
import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.Difficulty;
import org.hotea.proiectjava.trekit.Models.Region;
import org.hotea.proiectjava.trekit.Models.Trail;

import javax.xml.transform.Result;
import java.io.File;
import java.io.InputStream;
import java.lang.annotation.Target;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository pentru trail
 */
public class TrailRepository {
    public List<Trail> getAllTrails() {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT t.trail_id,t.name,t.length,t.average_duration,r.region_id,r.name,d.difficulty_id,d.name FROM trails t INNER JOIN regions r on t.region_id = r.region_id INNER JOIN difficulty d on t.difficulty_id = d.difficulty_id";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Trail> allTrails = new ArrayList<>();
            while (resultSet.next()) {
                Trail trail = constructTrail(resultSet);
//                resultSet.next();
                allTrails.add(trail);

            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            System.out.println("ALL TRAILS FOUND : " + allTrails.size());
            return allTrails;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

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
     * Inserarea trail
     *
     * @param trail
     */
    public void insertTrail(Trail trail) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "INSERT INTO trails (name,length,region_id,difficulty_id,average_duration) VALUES (?,?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, trail.getName());
            preparedStatement.setDouble(2, trail.getLength());
            preparedStatement.setInt(3, trail.getRegion().getRegionId());
            preparedStatement.setInt(4, trail.getDiffculty().getId());
            preparedStatement.setInt(5, trail.getDuration());
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Metoda pentru creearea unui trail din datele din query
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
            System.out.println("TRAIL DIN NOUA METODA: ");
            System.out.println(trail);
            return trail;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    public List<Trail_ImageDTO> getTrailImages() {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT * FROM trail_images";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            List<Trail_ImageDTO> trailImageDTOS=new ArrayList<>();

            while (rs.next()) {
                String path = rs.getString("image_url");
                int id=rs.getInt("trail_id");
//                InputStream is = getClass().getResourceAsStream(path);
//                if (is == null) {
//                    System.out.println("NU GASESC: " + path);
//                    continue;
//                }

                trailImageDTOS.add(new Trail_ImageDTO(id,path));
            }
            preparedStatement.close();
            connection.close();
//            System.out.println("TRAIL IMAGES: " + imagePaths);
            System.out.println(trailImageDTOS);
            return trailImageDTOS;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }
}

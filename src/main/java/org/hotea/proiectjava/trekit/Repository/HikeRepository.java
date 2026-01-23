package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.Difficulty;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.ImageDB;
import org.hotea.proiectjava.trekit.Models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * * Repository pentru operații CRUD asupra entității Hike
 */

public class HikeRepository {
    /**
     * Inserează în baza de date o drumeție transmisă
     *
     * @param hike
     * @return id ul drumeției noi inserate
     */
    public int insertHike(Hike hike) {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "INSERT INTO hikes (title,location,distance,duration,start_date,end_date,user_id,difficulty_id,trail_id) VALUES (?,?,?,?,?,?,?,?,?) RETURNING hike_id";
            System.out.println("HIKE DIFFICULTY: " + hike.getDifficulty());
            User currentUser = App.getContext().getCurrentUser();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, hike.getTitle());
            preparedStatement.setString(2, hike.getLocation());
            preparedStatement.setDouble(3, hike.getDistance());
            preparedStatement.setInt(4, hike.getDuration());
            preparedStatement.setObject(5, hike.getStartDate());
            preparedStatement.setObject(6, hike.getEndDate());
            preparedStatement.setInt(7, currentUser.getId());
            preparedStatement.setInt(8, hike.getDifficultyEntity().getId());
            System.out.println("INAINTE DE ");
            if (hike.getTrailId() != 0)
                preparedStatement.setInt(9, hike.getTrailId());
            else preparedStatement.setNull(9, java.sql.Types.INTEGER);
//            preparedStatement.setInt(7, Session.getInstance().getCurrentUser().ge);
            System.out.println("INAINTE DE INSERARE");
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("AICI");
            int id = 0;
            while (resultSet.next()) {
                id = resultSet.getInt("hike_id");
                System.out.println(id);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return id;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return 0;
    }

    /**
     * Editeaza, modifică o drumetie
     *
     * @param hike
     */
    public void editHike(Hike hike) {
        System.out.println(hike);
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "UPDATE hikes SET title = ?, location = ?, distance = ?, duration = ?, start_date = ?, end_date = ?, user_id = ?, difficulty_id = ? WHERE hike_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, hike.getTitle());
            preparedStatement.setString(2, hike.getLocation());
            preparedStatement.setDouble(3, hike.getDistance());
            preparedStatement.setInt(4, hike.getDuration());
            preparedStatement.setObject(5, hike.getStartDate());
            preparedStatement.setObject(6, hike.getEndDate());
            preparedStatement.setInt(7, App.getContext().getCurrentUser().getId());
            preparedStatement.setInt(8, hike.getDifficultyEntity().getId());
            preparedStatement.setInt(9, hike.getHikeId());
            preparedStatement.executeUpdate();
            System.out.println("UPDATE DONE");
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Sterge o drumetie
     *
     * @param hikeId
     */
    public void deleteHike(int hikeId) {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "DELETE FROM hikes where hike_id = ? ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, hikeId);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
            System.out.println("DELETED");
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    public Hike getHikeById(int hikeId) {
        Connection connection = Database.connectToDatabase();
        try {

            String sql = "SELECT h.hike_id,h.title, h.location, h.distance, h.duration, h.start_date, h.end_date, d.difficulty_id, d.name,h.trail_id FROM hikes h JOIN difficulty d ON h.difficulty_id = d.difficulty_id WHERE h.hike_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, hikeId);
            ResultSet resultSet = preparedStatement.executeQuery();
            Hike hike = null;
            while (resultSet.next()) {
                int hikeID=resultSet.getInt(1);
                String title = resultSet.getString(2);
                String location = resultSet.getString(3);
                double distance = resultSet.getDouble(4);
                int duration = resultSet.getInt(5);
                LocalDate startDate = resultSet.getObject(6, LocalDate.class);
                LocalDate endDate = resultSet.getObject(7, LocalDate.class);
                int difficultyId = resultSet.getInt(8);
                String difficultyName = resultSet.getString(9);
                int trail_id=resultSet.getInt(10);
                hike = new Hike(hikeId,title, location, distance, duration, startDate, endDate, new Difficulty(difficultyId, difficultyName),trail_id);


            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return hike;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Insereaza imaginile respective
     *
     * @param imageDBS
     */
    public void insertImages(List<ImageDB> imageDBS) {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "INSERT INTO images (path,hike_id) VALUES (?, ?) ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            System.out.println("IMAGES TO BE INSERTED : " + imageDBS.size());
            for (ImageDB imageDB : imageDBS) {
                preparedStatement.setString(1, imageDB.getPath());
                preparedStatement.setInt(2, imageDB.getHikeId());
                preparedStatement.addBatch();
            }
            preparedStatement.executeBatch();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Returneaza lista drumetiilor userului logat
     *
     * @return lista de drumetii
     */
    public List<Hike> getHikes() {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT h.title, h.location, h.distance, h.duration, h.start_date, h.end_date,h.user_id,h.hike_id, d.difficulty_id, d.name,h.trail_id FROM hikes h JOIN difficulty d ON h.difficulty_id = d.difficulty_id WHERE h.user_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, App.getContext().getCurrentUser().getId());

            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Hike> hikeList = new ArrayList<>();
            while (resultSet.next()) {
//                int id=resultSet.getInt(1);
                System.out.println("EXISTA CEVA");
                String title = resultSet.getString(1);
                String location = resultSet.getString(2);
                double distance = resultSet.getDouble(3);
                int duration = resultSet.getInt(4);

//                Duration days = Duration.ofDays(resultSet.getInt(4));
//                Duration hours = Duration.ofHours(resultSet.getInt(4));
//                Duration minutes = Duration.ofMinutes(resultSet.getInt(4));
                LocalDate startDate = resultSet.getDate(5).toLocalDate();
                LocalDate endDate = resultSet.getDate(6).toLocalDate();
                int user_id = resultSet.getInt(7);
                int hike_id = resultSet.getInt(8);
                int difficultyId = resultSet.getInt(9);
                String difficultyLevel = resultSet.getString(10);
                int trailId = resultSet.getInt(11);
                System.out.println(title + " " + location + " " + distance + " " + user_id + ' ' + hike_id);
                String mainImagePath = ImageRepository.getMainImage(hike_id);
                System.out.println("IMAGE PATH: " + mainImagePath);
                hikeList.add(new Hike(hike_id, title, location, distance, duration, startDate, endDate, mainImagePath, new Difficulty(difficultyId, difficultyLevel), trailId));

            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return hikeList;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Ia lista de drumetii fara imagini
     *
     * @return
     */
    public List<Hike> getHikesWithoutImages() {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT h.title, h.location, h.distance, h.duration, h.start_date, h.end_date,h.user_id,h.hike_id, d.difficulty_id, d.name,h.trail_id FROM hikes h JOIN difficulty d ON h.difficulty_id = d.difficulty_id WHERE h.user_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, App.getContext().getCurrentUser().getId());

            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Hike> hikeList = new ArrayList<>();
            while (resultSet.next()) {
//                int id=resultSet.getInt(1);
                System.out.println("EXISTA CEVA");
                String title = resultSet.getString(1);
                String location = resultSet.getString(2);
                double distance = resultSet.getDouble(3);
                int duration = resultSet.getInt(4);

//                Duration days = Duration.ofDays(resultSet.getInt(4));
//                Duration hours = Duration.ofHours(resultSet.getInt(4));
//                Duration minutes = Duration.ofMinutes(resultSet.getInt(4));
                LocalDate startDate = resultSet.getDate(5).toLocalDate();
                LocalDate endDate = resultSet.getDate(6).toLocalDate();
                int user_id = resultSet.getInt(7);
                int hike_id = resultSet.getInt(8);
                int difficultyId = resultSet.getInt(9);
                String difficulty = resultSet.getString(10);
                int trailId = resultSet.getInt(11);
                System.out.println(title + " " + location + " " + distance + " " + user_id + ' ' + hike_id);
                hikeList.add(new Hike(hike_id, title, location, distance, duration, startDate, endDate, new Difficulty(difficultyId, difficulty), trailId));

            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return hikeList;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Ia drumetiile recente
     *
     * @return lista de drumetii recente
     */
    public List<Hike> getRecentHikes() {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT h.title, h.location, h.distance, h.duration, h.start_date, h.end_date,h.user_id,h.hike_id, d.difficulty_id, d.name,h.trail_id FROM hikes h JOIN difficulty d ON h.difficulty_id = d.difficulty_id WHERE h.user_id = ? ORDER BY h.end_date";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, App.getContext().getCurrentUser().getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Hike> hikes = new ArrayList<>();
            while (resultSet.next()) {

                String title = resultSet.getString(1);
                String location = resultSet.getString(2);
                double distance = resultSet.getDouble(3);
                int duration = resultSet.getInt(4);
                LocalDate startDate = resultSet.getDate(5).toLocalDate();
                LocalDate endDate = resultSet.getDate(6).toLocalDate();
                int user_id = resultSet.getInt(7);
                int hike_id = resultSet.getInt(8);
                int difficultyId = resultSet.getInt(9);
                String difficulty = resultSet.getString(10);
                int trailId = resultSet.getInt(11);
                System.out.println(title + " " + location + " " + distance + " " + user_id + ' ' + hike_id);
                String mainImagePath = ImageRepository.getMainImage(hike_id);
                hikes.add(new Hike(hike_id, title, location, distance, duration, startDate, endDate, mainImagePath, new Difficulty(difficultyId, difficulty), trailId));
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return hikes;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }


}

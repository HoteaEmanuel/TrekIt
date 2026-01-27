package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.Difficulty;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Year;
import java.util.*;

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
            if (hike.getTrailId() != 0)
                preparedStatement.setInt(9, hike.getTrailId());
            else preparedStatement.setNull(9, java.sql.Types.INTEGER);
            ResultSet resultSet = preparedStatement.executeQuery();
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
     * @param hike - drumetia transmisa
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
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Sterge o drumetie
     *
     * @param hikeId - drumetia transmisa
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
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Returneaza o drumetie care are id ul transmis
     * @param hikeId
     * @return
     */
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
                hikeList.add(buildHike(resultSet));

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
     * Returneaza lista de drumetii a userului logat fara imagini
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
                System.out.println("EXISTA CEVA");
                Hike hike=buildHike(resultSet);
                hike.setMainImagePath("");
                hikeList.add(buildHike(resultSet));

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
     * Returneaza lista de  drumetii recente a userului logat
     *
     * @return lista de drumetii recente
     */
    public List<Hike> getRecentHikes() {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT h.title, h.location, h.distance, h.duration, h.start_date, h.end_date,h.user_id,h.hike_id, d.difficulty_id, d.name,h.trail_id FROM hikes h JOIN difficulty d ON h.difficulty_id = d.difficulty_id WHERE h.user_id = ? ORDER BY h.end_date";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, App.getContext().getCurrentUser().getId());
            return getHikes(connection, preparedStatement);

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Construieste o drumetie
     * @param resultSet
     * @return Hike - o noua drumetie
     */
    public Hike buildHike(ResultSet resultSet) {
        try {
            String title = resultSet.getString(1);
            String location = resultSet.getString(2);
            double distance = resultSet.getDouble(3);
            int duration = resultSet.getInt(4);
            LocalDate startDate = resultSet.getDate(5).toLocalDate();
            LocalDate endDate = resultSet.getDate(6).toLocalDate();
            int user_id = resultSet.getInt(7);
            int hike_id = resultSet.getInt(8);
            int difficultyId = resultSet.getInt(9);
            String difficultyLevel = resultSet.getString(10);
            int trailId = resultSet.getInt(11);
            System.out.println(title + " " + location + " " + distance + " " + user_id + ' ' + hike_id);
            String mainImagePath = ImageRepository.getMainImage(hike_id);
            return new Hike(hike_id, title, location, distance, duration, startDate, endDate, mainImagePath, new Difficulty(difficultyId, difficultyLevel), trailId);
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza lista de drumetii care s-au desfasurat in ultimii *years* ani
     * @param years - numarul de ani
     * @return lista de drumetii din ultimii *years* ani
     */
    public List<Hike> getHikesInPeriodYears(int years)
    {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT h.title, h.location, h.distance, h.duration, h.start_date, h.end_date,h.user_id,h.hike_id, d.difficulty_id, d.name,h.trail_id FROM hikes h JOIN difficulty d ON h.difficulty_id = d.difficulty_id WHERE h.user_id = ? AND h.end_date >= CURRENT_DATE -  ( ? * INTERVAL '1 year'  )";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, App.getContext().getCurrentUser().getId());
            preparedStatement.setInt(2,years);
            return getHikes(connection, preparedStatement);

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza lista de drumetii care s-au desfasurat intr un an anume
     * @param year
     * @return
     */
    public List<Hike> getHikesByYear(int year)
    {
        try{
            Connection connection= Database.connectToDatabase();
            LocalDate start = LocalDate.of(year, 1, 1);
            LocalDate end   = start.plusYears(1);
            String sql = "SELECT h.title, h.location, h.distance, h.duration, h.start_date, h.end_date,h.user_id,h.hike_id, d.difficulty_id, d.name, h.trail_id FROM hikes h JOIN difficulty d ON h.difficulty_id = d.difficulty_id WHERE h.user_id = ? AND h.start_date>= ? and h.end_date < ?";
            PreparedStatement preparedStatement= connection.prepareStatement(sql);
            preparedStatement.setInt(1, App.getContext().getCurrentUser().getId());
            preparedStatement.setDate(2,java.sql.Date.valueOf(start));
            preparedStatement.setDate(3,java.sql.Date.valueOf(end));
            System.out.println("HIKES BY YEAR: " + year);
            return helper(connection, preparedStatement);

        }
        catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
        return null;
    }


    public HashMap<Integer,Integer> getTotalHikesByYears()
    {
        try{
            Connection connection= Database.connectToDatabase();
            String sql = "SELECT EXTRACT(YEAR FROM end_date),COUNT(DISTINCT h.hike_id) FROM hikes h  GROUP BY EXTRACT(YEAR from end_date)";
            PreparedStatement preparedStatement= connection.prepareStatement(sql);
            HashMap<Integer,Integer> hikesByYear=new HashMap<>();
            ResultSet resultSet=preparedStatement.executeQuery();
            while(resultSet.next())
            {
                hikesByYear.put(resultSet.getInt(1),resultSet.getInt(2));
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return hikesByYear;
//            return helper(connection, preparedStatement);

        }
        catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Metoda ajutatoare care creeaza o lista de drumetii dintr un resultSet
     * @param connection - conexiunea la baza de date
     * @param preparedStatement
     * @return
     * @throws SQLException
     */
    private List<Hike> helper(Connection connection, PreparedStatement preparedStatement) throws SQLException {
        ResultSet resultSet= preparedStatement.executeQuery();

        List<Hike> hikes = new ArrayList<>();
        while (resultSet.next()) {
            hikes.add(buildHike(resultSet));
        }
        resultSet.close();
        preparedStatement.close();
        connection.close();
        System.out.println(hikes);
        return hikes;
    }

    /**
     * Metoda care apeleaza helper
     * @param connection
     * @param preparedStatement
     * @return
     * @throws SQLException
     */
    private List<Hike> getHikes(Connection connection, PreparedStatement preparedStatement) throws SQLException {
        return helper(connection, preparedStatement);
    }

    /**
     * Returneaza anul celei mai veche drumetii
     * @return
     */
    public int getEarliestHikeYear()
    {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT MIN(start_date) from hikes WHERE user_id = ? group by user_id";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, App.getContext().getCurrentUser().getId());
           ResultSet resultSet= preparedStatement.executeQuery();
           Date date=null;
           if(resultSet.next()) {
               date = resultSet.getDate(1);
           }
           resultSet.close();
           preparedStatement.close();
           connection.close();
            if(date==null) return Year.now().getValue();
            LocalDate localDate = LocalDate.parse(date.toString());


            return localDate.getYear();


        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return 0;
    }
    public int getOldestHikeYear(){
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT MIN(start_date) from hikes";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet= preparedStatement.executeQuery();
            Date date=null;
            if(resultSet.next()) {
                date = resultSet.getDate(1);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            if(date==null) return Year.now().getValue();
            LocalDate localDate = LocalDate.parse(date.toString());


            return localDate.getYear();


        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return 0;
    }

}

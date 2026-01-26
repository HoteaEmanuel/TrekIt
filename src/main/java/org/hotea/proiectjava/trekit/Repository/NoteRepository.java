package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.Context.Context;
import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.Note;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository pentru notițe
 */
public class NoteRepository {
    /**
     * Insereaza o noua notita, corespunzatoare unei drumetii
     * @param note - notita de inserat
     */
    public void insertNote(Note note) {
        Connection connection = Database.connectToDatabase();
        String sql = "INSERT  INTO notes (title,description,hike_id) VALUES (?,?,?)";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, note.getTitle());
            preparedStatement.setString(2, note.getDescription());
            preparedStatement.setInt(3, note.getHikeId());
            System.out.println(note);
            System.out.println("INSERT NOTE: " + preparedStatement);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Ia lista notițelor unei drumetii
     * @param hike_id - id ul drumetiei
     * @return lista de notițe a unei drumetii
     */
    public List<Note> getHikeNotes(int hike_id) {
        Connection connection = Database.connectToDatabase();
        String sql = "SELECT * FROM notes WHERE hike_id= ? ";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, hike_id);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Note> notes = new ArrayList<>();
            while (resultSet.next()) {
                String title = resultSet.getString(1);
                String description = resultSet.getString(2);
                int hikeId = resultSet.getInt(3);
                int noteId = resultSet.getInt(4);
                LocalDateTime createdAt = resultSet.getObject(5, LocalDateTime.class);
                notes.add(new Note(title, description, hikeId, noteId, createdAt));
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return notes;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Sterge o notita corespunzatoare unei drumetii
     * @param noteId id ul notitei
     */
    public void deleteNote(int noteId) {
        Connection connection = Database.connectToDatabase();
        String sql = "DELETE FROM notes WHERE note_id=?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, noteId);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Salveaza o notita deja existenta
     * @param note
     */
    public void saveNote(Note note) {
        Connection connection = Database.connectToDatabase();
        String sql = "UPDATE notes SET title=?, description=? WHERE note_id = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, note.getTitle());
            preparedStatement.setString(2, note.getDescription());
            preparedStatement.setInt(3, note.getNoteId());

            System.out.println("PREPARED STATEMENTE: " + preparedStatement);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }
}

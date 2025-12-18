package TestUtils;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Context.Context;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.User;
import org.hotea.proiectjava.trekit.Utils.HikesUtils;
import org.hotea.proiectjava.trekit.Utils.SortingHikes;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SortHikesTest {
    @DisplayName("Sortare Titlu Hikes Ascendent")
    @Test
    void TestSortAscByTitleHikes() {
        Context context = new Context();
        App.setContext(context);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = App.getContext().getAllHikes();
        System.out.println("HIKES DIN TEST: " + hikes);
        SortingHikes.sortareNume(hikes, 1);
        System.out.println("HIKES DIN TEST DUPA SORTARE: " + hikes);
        for (int i = 0; i < hikes.size() - 1; i++) {
            assertTrue(
                    hikes.get(i).getTitle().compareTo(hikes.get(i + 1).getTitle()) <= 0,
                    "Ordine gresita la pozitia " + i
            );

        }
    }

    @DisplayName("Sortare Titlu Hikes Descendent ")
    @Test
    void TestSortDescByTitleHikes() {
        Context context = new Context();
        App.setContext(context);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = App.getContext().getAllHikes();
        System.out.println("HIKES DIN TEST: " + hikes);
        SortingHikes.sortareNume(hikes, -1);
        System.out.println("HIKES DIN TEST DUPA SORT: " + hikes);
        for (int i = 0; i < hikes.size() - 1; i++) {
            assertTrue(
                    hikes.get(i).getTitle().compareTo(hikes.get(i + 1).getTitle()) >= 0,
                    "Ordine gresita la pozitia " + i
            );

        }
    }

    @DisplayName("Sortare Distanta Hikes Ascendent")
    @Test
    void TestSortHikesByDurationAsc() {
        Context context = new Context();
        App.setContext(context);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = App.getContext().getAllHikes();
        System.out.println("HIKES DIN TEST: " + hikes);
        SortingHikes.sortareDurata(hikes, 1);
        for (int i = 0; i < hikes.size() - 1; i++) {
            assertTrue(
                    hikes.get(i).getDuration() <= hikes.get(i + 1).getDuration(),
                    "Ordine gresita la pozitia " + i
            );

        }
    }

    @DisplayName("Sortare Distanta Hikes Descendent")
    @Test
    void TestSortHikesByDurationDesc() {
        Context context = new Context();
        App.setContext(context);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = App.getContext().getAllHikes();
        System.out.println("HIKES DIN TEST: " + hikes);
        SortingHikes.sortareDurata(hikes, -1);
        for (int i = 0; i < hikes.size() - 1; i++) {
            assertTrue(
                    hikes.get(i).getDuration() >= hikes.get(i + 1).getDuration(),
                    "Ordine gresita la pozitia " + i
            );

        }
    }

    @DisplayName("Sortare Dificultate Hikes Ascendent")
    @Test
    void TestSortByDiffHikesAsc() {
        Context context = new Context();
        App.setContext(context);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = App.getContext().getAllHikes();
        System.out.println("HIKES DIN TEST: " + hikes);
        SortingHikes.sortareDificultate(hikes, 1);
        System.out.println("HIKES DUPA SORT DIFICULTATE: " + hikes);
        for (int i = 0; i < hikes.size() - 1; i++) {
            assertTrue(
                    HikesUtils.convertDifficultyToNumber(hikes.get(i).getDifficulty()) <= HikesUtils.convertDifficultyToNumber(hikes.get(i + 1).getDifficulty()),
                    "Ordine gresita la pozitia " + i
            );

        }
    }

    @DisplayName("Sortare Dificultate Hikes Descendent")
    @Test
    void TestSortByDiffHikesDesc() {
        Context context = new Context();
        App.setContext(context);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = App.getContext().getAllHikes();
        System.out.println("HIKES DIN TEST: " + hikes);
        SortingHikes.sortareDificultate(hikes, -1);
        System.out.println("HIKES DUPA SORT DIFICULTATE: " + hikes);
        for (int i = 0; i < hikes.size() - 1; i++) {
            assertTrue(
                    HikesUtils.convertDifficultyToNumber(hikes.get(i).getDifficulty()) >= HikesUtils.convertDifficultyToNumber(hikes.get(i + 1).getDifficulty()),
                    "Ordine gresita la pozitia " + i
            );

        }
    }

    @DisplayName("Sortare Data Hikes Ascendent")
    @Test
    void TestSortByStartDateHikesAsc() {
        Context context = new Context();
        App.setContext(context);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = App.getContext().getAllHikes();
        System.out.println("HIKES DIN TEST: " + hikes);
        SortingHikes.sortareData(hikes, 1);
        System.out.println("HIKES DUPA SORT DATA: " + hikes);
        for (int i = 0; i < hikes.size() - 1; i++) {
            assertTrue(
                    hikes.get(i).getStartDate().isBefore(hikes.get(i + 1).getStartDate()),
                    "Ordine gresita la pozitia " + i
            );

        }
    }

    @DisplayName("Sortare Data Hikes Descendent")
    @Test
    void TestSortByStartDateHikesDesc() {

        Context context = new Context();
        App.setContext(context);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = App.getContext().getAllHikes();
        System.out.println("HIKES DIN TEST: " + hikes);
        SortingHikes.sortareData(hikes, -1);
        System.out.println("HIKES DUPA SORT DATA: " + hikes);
        for (int i = 0; i < hikes.size() - 1; i++) {
            assertTrue(
                    hikes.get(i).getStartDate().isAfter(hikes.get(i + 1).getStartDate()),
                    "Ordine gresita la pozitia " + i
            );

        }
    }

}

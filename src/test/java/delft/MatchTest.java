package delft;
import com.tennisteam.model.Match;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MatchTest {
    @Test
    public void test1(){
        LocalDate date = LocalDate.of(2020, 1, 1);
        String teamA = "Team A";
        String teamB = "Team B";
        String playerA = "Alice";
        String playerB = "Bob";
        String scoreA = "6-3";
        String scoreB = "3-6";

        Match match = new Match(date, teamA, teamB, playerA, playerB, scoreA, scoreB);

        assertEquals(date, match.getDate());
        assertEquals(teamA, match.getTeamA());
        assertEquals(teamB, match.getTeamB());
        assertEquals(playerA, match.getPlayerA());
        assertEquals(playerB, match.getPlayerB());
        assertEquals(scoreA, match.getScoreA());
        assertEquals(scoreB, match.getScoreB());
    }

    @Test
    void testMatchWithDifferentValues() {
        LocalDate date = LocalDate.now();
        Match match = new Match(date, "Lions", "Tigers", "Serena", "Venus", "6-4", "4-6");

        assertNotNull(match);
        assertEquals("Lions", match.getTeamA());
        assertEquals("Tigers", match.getTeamB());
        assertEquals("Serena", match.getPlayerA());
        assertEquals("Venus", match.getPlayerB());
        assertEquals("6-4", match.getScoreA());
        assertEquals("4-6", match.getScoreB());
        assertEquals(date, match.getDate());
    }

    @Test
    void testNullValuesAllowed() {
        LocalDate date = LocalDate.now();
        Match match = new Match(date, null, null, null, null, null, null);

        assertEquals(date, match.getDate());
        assertNull(match.getTeamA());
        assertNull(match.getTeamB());
    }

    @ParameterizedTest
    @CsvSource({
            "2024-05-01, Tigers, Lions, Alice, Bob, 6-3, 4-6",
            "2024-06-15, Eagles, Hawks, John, Mike, 7-5, 6-4",
            "2024-07-20, Panthers, Wolves, Sara, Emma, 6-0, 6-1"
    })
    @DisplayName("Test Match constructor and getters")
    void testMatchConstructorAndGetters(String date, String teamA, String teamB,
                                        String playerA, String playerB, String scoreA, String scoreB) {
        Match match = new Match(LocalDate.parse(date), teamA, teamB, playerA, playerB, scoreA, scoreB);

        assertEquals(LocalDate.parse(date), match.getDate());
        assertEquals(teamA, match.getTeamA());
        assertEquals(teamB, match.getTeamB());
        assertEquals(playerA, match.getPlayerA());
        assertEquals(playerB, match.getPlayerB());
        assertEquals(scoreA, match.getScoreA());
        assertEquals(scoreB, match.getScoreB());
    }




}














package test;

import main.cards.systems.BaseGame;
import main.cards.GameConfig;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

public class TestBaseGameSystem {
    @Test
    public void testCreation() throws Exception {
        var gameSys = new BaseGame(new GameConfig(2, 0, 2, 100), List.of("P1", "P2"));
    }

    @Test
    public void testReset() throws Exception {
        var gameSys = new BaseGame(new GameConfig(2, 0, 2, 100), List.of("P1", "P2"));
        gameSys.gotoInitialState();
    }

    @Test
    public void gotoNextPlayer() throws Exception {
        var gameSys = new BaseGame(new GameConfig(2, 0, 2, 100), List.of("P1", "P2"));

    }

}

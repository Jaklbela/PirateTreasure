package io.github.jaklbela.utils;

import static io.github.jaklbela.game.GameSettings.localizationBundle;

public class LevelManager {
    private static final Level[] levelsArray = new Level[] {
        new Level(localizationBundle.get("level1Name"), "maps/level1.tmx"),
        new Level(localizationBundle.get("level2Name"), "maps/level2.tmx"),
        new Level(localizationBundle.get("level3Name"), "maps/level3.tmx")
    };

    public static Level getLevel(int levelIdx) {
        levelsArray[levelIdx].updateIsAvailable();
        return levelsArray[levelIdx];
    }

    public static boolean isLevelAvailable(int levelIdx) {
        if (levelIdx == 0) return true;
        return MemoryManager.loadLevelState(levelsArray[levelIdx - 1].getName());
    }

    public static Level[] getAllLevels() {
        return levelsArray;
    }

}

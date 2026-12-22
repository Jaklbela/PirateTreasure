package io.github.jaklbela.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import io.github.jaklbela.Main;
import io.github.jaklbela.ui.components.LiveBackground;
import io.github.jaklbela.ui.screens.MenuUi;
import io.github.jaklbela.utils.Level;
import io.github.jaklbela.utils.LevelManager;

public class MenuScreen extends BaseScreen {
    private final MenuUi menuUi;
    public MenuScreen(Main mainClass) {
        super(mainClass);
        menuUi = new MenuUi(mainClass.skin);
        baseStage.addActor(menuUi);
        setListeners();
    }

    @Override
    public void show() {
        super.show();
        updateList();
    }

    private void updateList() {

        String[] levelList = new String[LevelManager.getAllLevels().length];
        for (int i = 0; i < LevelManager.getAllLevels().length; i++) {
            Level level = LevelManager.getAllLevels()[i];
            levelList[i] = level.getName() + (LevelManager.isLevelAvailable(i) ? "" : " (-)");
        }
        menuUi.listView.setItems(levelList);
    }

    private void setListeners() {
        menuUi.exitButton.addListener(onButtonExitClickedListener);
        menuUi.startButton.addListener(onButtonStartClickedListener);
        menuUi.settingsButton.addListener(onButtonSettingsClickedListener);
    }

    ClickListener onButtonExitClickedListener = new ClickListener() {
        @Override
        public void clicked(InputEvent event, float x, float y) {
            Gdx.app.exit();
        }
    };

    ClickListener onButtonStartClickedListener = new ClickListener() {
        @Override
        public void clicked(InputEvent event, float x, float y) {
            menuUi.listView.getSelectedIndex();
            if (!LevelManager.isLevelAvailable(menuUi.listView.getSelectedIndex())) return;
            mainClass.gameScreen.setLevel(LevelManager.getLevel(menuUi.listView.getSelectedIndex())); //later
            mainClass.setScreen(mainClass.gameScreen);
        }
    };

    ClickListener onButtonSettingsClickedListener = new ClickListener() {
        @Override
        public void clicked(InputEvent event, float x, float y) {
            mainClass.setScreen(mainClass.settingsScreen);
        }
    };

    @Override
    public void dispose() {
        super.dispose();
        menuUi.dispose();
    }
}

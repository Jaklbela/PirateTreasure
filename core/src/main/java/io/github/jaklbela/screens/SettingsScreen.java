package io.github.jaklbela.screens;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import io.github.jaklbela.Main;
import io.github.jaklbela.ui.screens.SettingsUi;

public class SettingsScreen extends BaseScreen {

    private SettingsUi settingsUi;
    public SettingsScreen(Main mainClass) {
        super(mainClass);
        settingsUi = new SettingsUi(mainClass.skin);
        baseStage.addActor(settingsUi);
        setListeners();
    }

    @Override
    public void show() {
        super.show();
    }

    private void setListeners() {
        settingsUi.homeButton.addListener(onButtonHomeClickedListener);
        settingsUi.resetLevelsButton.addListener(onButtonResetLevelsClickedListener);
    }

    ClickListener onButtonHomeClickedListener = new ClickListener() {
        @Override
        public void clicked(InputEvent event, float x, float y) {
            mainClass.setScreen(mainClass.menuScreen);
        }
    };

    ClickListener onButtonResetLevelsClickedListener = new ClickListener() {
        @Override
        public void clicked(InputEvent event, float x, float y) {
            // TODO: implement levels reset logic
        }
    };


    @Override
    public void dispose() {
        super.dispose();
        settingsUi.dispose();
    }
}

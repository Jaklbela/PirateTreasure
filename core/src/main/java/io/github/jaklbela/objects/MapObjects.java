package io.github.jaklbela.objects;

public enum MapObjects {
    PLAYER("player"),
    ENEMY("enemyStar"),
    PIT("pit"),
    FINISH("finishLine"),
    COIN("diamond"),
    LADDER("ladder"),
    BONUS("bonusBlock");

    private final String name;

    MapObjects(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

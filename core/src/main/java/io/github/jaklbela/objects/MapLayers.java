package io.github.jaklbela.objects;

public enum MapLayers {
    FLOOR_AND_WALL("floorAndWallsCollider"),
    ACTOR("actors"),
    INTERACTIVE_OBJECTS("interactiveObjects");

    public final String name;

    MapLayers(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

package io.github.jaklbela.objects.characters;

import com.badlogic.gdx.scenes.scene2d.ui.Image;

import io.github.jaklbela.objects.PhysicalObject;

public class PhysicalActor extends Image {
    private PhysicalObject physicalObject;

    public void setPhysicalObject(PhysicalObject physicalObject) {
        this.physicalObject = physicalObject;
    }

    protected PhysicalObject getPhysicalObject() {
        return physicalObject;
    }

}

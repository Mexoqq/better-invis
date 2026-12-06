package dev.betterinvis;

import net.minecraft.client.model.geom.ModelPart;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/** Remembers which model parts are the second skin layer (hat, jacket, sleeves, pants). */
public final class LayerParts {
    public static final Set<ModelPart> SET = Collections.newSetFromMap(new WeakHashMap<>());
    private LayerParts() {}
}

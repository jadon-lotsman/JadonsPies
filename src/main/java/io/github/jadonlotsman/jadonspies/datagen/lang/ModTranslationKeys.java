package io.github.jadonlotsman.jadonspies.datagen.lang;

import io.github.jadonlotsman.jadonspies.JadonsPies;

public class ModTranslationKeys {

    private ModTranslationKeys() {
    }

    public static String stat(String name) {
        return "stat." + JadonsPies.MODID + "." + name;
    }

    public static String advancement(String key, String type) {
        return "advancements." + JadonsPies.MODID + "." + key + "." + type;
    }
}

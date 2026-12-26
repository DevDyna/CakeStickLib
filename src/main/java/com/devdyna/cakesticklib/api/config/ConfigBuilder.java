package com.devdyna.cakesticklib.api.config;

import java.util.*;
import java.util.function.Function;

import com.devdyna.cakesticklib.api.datagen.LangGenerators;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.*;

public class ConfigBuilder {

    private final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private final Map<String, String> titles = new HashMap<>();
    private final Map<String, String> chapters = new HashMap<>();
    private final Map<String, ConfigValue<?>> values = new HashMap<>();

    private final Type type;
    private final String modname;

    public static ConfigBuilder of(Type type, String mod) {
        return new ConfigBuilder(type, mod);
    }

    public ConfigBuilder(Type type, String mod) {
        this.type = type;
        this.modname = mod;
    }

    public ConfigBuilder push(String key, String display) {
        chapters.put(modname + ".configuration." + key, display);
        BUILDER.push(key);
        return this;
    }

    public ConfigBuilder pop() {
        BUILDER.pop();
        return this;
    }

    public void register(ModContainer c) {
        c.registerConfig(type, BUILDER.build());
    }

    public <T extends ConfigValue<?>> ConfigBuilder key(
            String key,
            String title,
            String display,
            Function<ModConfigSpec.Builder, T> builder) {

        titles.put(modname + ".configuration." + key, title);
        values.put(key, builder.apply(BUILDER.comment(display)));

        return this;
    }

    public ConfigBuilder keyBoolean(String key, String title, String display, boolean base) {
        return key(key, title, display, b -> b.define(key, base));
    }

    public ConfigBuilder keyInt(String key, String title, String display, int base, int min, int max) {
        return key(key, title, display, b -> b.defineInRange(key, base, min, max));
    }

    public ConfigBuilder keyDouble(String key, String title, String display, double base, double min, double max) {
        return key(key, title, display, b -> b.defineInRange(key, base, min, max));
    }

    public ConfigBuilder keyString(String key, String title, String display, String base) {
        return key(key, title, display, b -> b.define(key, base));
    }

    public Getter getter() {
        return new Getter(values, titles, chapters);
    }

    public class Getter {

        private final Map<String, ConfigValue<?>> values;
        private final Map<String, String> titles;
        private final Map<String, String> chapters;

        Getter(
                Map<String, ConfigValue<?>> values,
                Map<String, String> titles,
                Map<String, String> chapters) {

            this.values = Map.copyOf(values);
            this.titles = Map.copyOf(titles);
            this.chapters = Map.copyOf(chapters);
        }

        @SuppressWarnings("unchecked")
        private <T extends ConfigValue<?>> T get(String key) {
            ConfigValue<?> value = values.get(key);

            if (value == null)
                throw new IllegalArgumentException("Unknown config key: " + key);

            return (T) value;
        }

        public BooleanValue getBoolean(String key) {
            return get(key);
        }

        public IntValue getInt(String key) {
            return get(key);
        }

        public DoubleValue getDouble(String key) {
            return get(key);
        }

        public String getString(String key) {
            return (String) get(key).get();
        }

        public <T extends LangGenerators> void datagen(T gen) {
            chapters.forEach(gen::add);
            titles.forEach(gen::add);
        }
    }
}

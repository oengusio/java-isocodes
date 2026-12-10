package net.oengus.isocodes.translation.driver.impl;

import net.oengus.isocodes.translation.driver.ITranslationDriver;

import java.nio.file.Path;
import java.util.Locale;

public class DummyTranslationDriver implements ITranslationDriver {
    @Override
    public void configureDirectory(String isoCode, Path directory) {
        //
    }

    @Override
    public void setLocale(Locale locale) {
        //
    }

    @Override
    public String translate(String isoCode, String message) {
        return message;
    }
}

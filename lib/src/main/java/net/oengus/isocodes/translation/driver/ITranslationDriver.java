package net.oengus.isocodes.translation.driver;

import net.oengus.isocodes.translation.ITranslator;

import java.nio.file.Path;
import java.util.Locale;

public interface ITranslationDriver extends ITranslator {
    void configureDirectory(String isoCode, Path directory);

    // TODO: is it smart to use the locale class? Stay tuned to find out
    void setLocale(Locale locale);
}

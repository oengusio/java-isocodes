package net.oengus.isocodes.database.languages;

import net.oengus.isocodes.database.adapter.impl.PhpIsocodesAdapter;
import net.oengus.isocodes.database.languages.impl.Languages;
import net.oengus.isocodes.database.languages.impl.LanguagesPartitioned;
import net.oengus.isocodes.translation.driver.impl.DummyTranslationDriver;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class LanguagesTest {

    private static final Path BASE_DIRECTORY = Path.of("src", "test", "resources", "fixture");

    private List<ILanguages> databases() {
        DummyTranslationDriver driver = new DummyTranslationDriver();

        return List.of(
            new Languages(new PhpIsocodesAdapter(BASE_DIRECTORY), driver),
            new LanguagesPartitioned(new PhpIsocodesAdapter(BASE_DIRECTORY), driver)
        );
    }

    @Test
    void getByAlpha2() {
        for (ILanguages languages : databases()) {
            Language language = languages.getByAlpha2("uk");

            assertEquals("Ukrainian", language.getName());
            assertEquals("Ukrainian", language.getLocalName());
            assertEquals("ukr", language.getAlpha3());
            assertEquals(Language.Scope.INDIVIDUAL, language.getScope());
            assertEquals(Language.Type.LIVING, language.getType());
            assertNull(language.getInvertedName());
            assertEquals("uk", language.getAlpha2());
        }
    }

    @Test
    void getByAlpha3() {
        for (ILanguages languages : databases()) {
            assertEquals("Ukrainian", languages.getByAlpha3("ukr").getName());
        }
    }

    @Test
    void languageWithInvertedName() {
        for (ILanguages languages : databases()) {
            assertEquals("North Ndebele", languages.getByAlpha2("nd").getInvertedName());
        }
    }

    @Test
    void languageWithoutAlpha2() {
        for (ILanguages languages : databases()) {
            Language language = languages.getByAlpha3("zxx");

            assertEquals("No linguistic content", language.getName());
            assertEquals(Language.Scope.SPECIAL, language.getScope());
            assertEquals(Language.Type.SPECIAL, language.getType());
            assertNull(language.getAlpha2());
        }
    }

    @Test
    void getByUnknownCodeReturnsNull() {
        for (ILanguages languages : databases()) {
            assertNull(languages.getByAlpha2("xx"));
            assertNull(languages.getByAlpha3("xxx"));
        }
    }

    @Test
    void iterationOverFullDatabase() {
        Languages languages = new Languages(new PhpIsocodesAdapter(BASE_DIRECTORY), new DummyTranslationDriver());

        int count = 0;

        for (Language ignored : languages) {
            count++;
        }

        assertEquals(4, count);
        assertEquals(4, languages.size());
    }
}

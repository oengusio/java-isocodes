package net.oengus.isocodes.database.scripts;

import net.oengus.isocodes.database.adapter.impl.PhpIsocodesAdapter;
import net.oengus.isocodes.translation.driver.impl.DummyTranslationDriver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ScriptsTest {

    private static final Path BASE_DIRECTORY = Path.of("src", "test", "resources", "fixture");

    private Scripts scripts;

    @BeforeEach
    void setUp() {
        scripts = new Scripts(new PhpIsocodesAdapter(BASE_DIRECTORY), new DummyTranslationDriver());
    }

    @Test
    void iteration() {
        int count = 0;

        for (Script ignored : scripts) {
            count++;
        }

        assertEquals(2, count);
        assertEquals(2, scripts.size());
    }

    @Test
    void getByAlpha4() {
        Script script = scripts.getByAlpha4("Latn");

        assertEquals("Latin", script.getName());
        assertEquals("Latin", script.getLocalName());
        assertEquals("Latn", script.getAlpha4());
        assertEquals("215", script.getNumericCode());
    }

    @Test
    void getByNumericCode() {
        assertEquals("Latin", scripts.getByNumericCode("215").getName());
    }

    @Test
    void getByUnknownCodeReturnsNull() {
        assertNull(scripts.getByAlpha4("Xxxx"));
        assertNull(scripts.getByNumericCode("000"));
    }
}

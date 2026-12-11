package net.oengus.isocodes.database.subdivisions;

import net.oengus.isocodes.database.adapter.impl.PhpIsocodesAdapter;
import net.oengus.isocodes.database.subdivisions.impl.Subdivisions;
import net.oengus.isocodes.database.subdivisions.impl.SubdivisionsPartitioned;
import net.oengus.isocodes.translation.driver.impl.DummyTranslationDriver;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SubdivisionsTest {

    private static final Path BASE_DIRECTORY = Path.of("src", "test", "resources", "fixture");

    private List<ISubdivisions> databases() {
        DummyTranslationDriver driver = new DummyTranslationDriver();

        return List.of(
            new Subdivisions(new PhpIsocodesAdapter(BASE_DIRECTORY), driver),
            new SubdivisionsPartitioned(new PhpIsocodesAdapter(BASE_DIRECTORY), driver)
        );
    }

    @Test
    void getByCode() {
        for (ISubdivisions subdivisions : databases()) {
            Subdivision subdivision = subdivisions.getByCode("UA-43");

            assertEquals("Avtonomna Respublika Krym", subdivision.getName());
            assertEquals("Avtonomna Respublika Krym", subdivision.getLocalName());
            assertEquals("UA-43", subdivision.getCode());
            assertEquals("Republic", subdivision.getType());
            assertNull(subdivision.getParent());
        }
    }

    @Test
    void getByCodeWithoutDashReturnsNull() {
        for (ISubdivisions subdivisions : databases()) {
            assertNull(subdivisions.getByCode("Unknown"));
        }
    }

    @Test
    void getByUnknownCodeReturnsNull() {
        for (ISubdivisions subdivisions : databases()) {
            assertNull(subdivisions.getByCode("UA-99"));
        }
    }

    @Test
    void getAllByCountryCode() {
        for (ISubdivisions subdivisions : databases()) {
            Map<String, Subdivision> ukraine = subdivisions.getAllByCountryCode("UA");

            assertEquals(2, ukraine.size());
            assertTrue(ukraine.containsKey("UA-43"));
            assertTrue(ukraine.containsKey("UA-40"));
            assertEquals("Republic", ukraine.get("UA-43").getType());
        }
    }

    @Test
    void getAllByUnknownCountryCodeReturnsEmpty() {
        for (ISubdivisions subdivisions : databases()) {
            assertTrue(subdivisions.getAllByCountryCode("ZZ").isEmpty());
        }
    }

    @Test
    void parentPresentOnlyInFullDatabase() {
        Subdivisions full = new Subdivisions(new PhpIsocodesAdapter(BASE_DIRECTORY), new DummyTranslationDriver());

        assertEquals("NL", full.getByCode("NL-AW").getParent());
    }

    @Test
    void parentAbsentInPartitionedDatabase() {
        SubdivisionsPartitioned partitioned = new SubdivisionsPartitioned(new PhpIsocodesAdapter(BASE_DIRECTORY), new DummyTranslationDriver());

        assertNull(partitioned.getByCode("NL-AW").getParent());
    }

    @Test
    void iterationOverFullDatabase() {
        Subdivisions subdivisions = new Subdivisions(new PhpIsocodesAdapter(BASE_DIRECTORY), new DummyTranslationDriver());

        int count = 0;

        for (Subdivision ignored : subdivisions) {
            count++;
        }

        assertEquals(4, count);
        assertEquals(4, subdivisions.size());
    }
}

package net.oengus.isocodes.database.subdivisions;

import java.util.Map;

public interface ISubdivisions extends Iterable<Subdivision> {

    Subdivision getByCode(String subdivisionCode);

    Map<String, Subdivision> getAllByCountryCode(String alpha2CountryCode);

    int size();
}
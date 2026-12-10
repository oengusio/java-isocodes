package net.oengus.isocodes.database.countries;

import net.oengus.isocodes.translation.ITranslator;

public class Country {

    private final ITranslator translator;
    private final String name;
    private final String alpha2;
    private final String alpha3;
    private final String numericCode;
    private final String flag;
    private final String officialName;
    private final String commonName;

    private String localName;

    public Country(ITranslator translator, String name, String alpha2, String alpha3, String numericCode, String flag, String officialName, String commonName) {
        this.translator = translator;
        this.name = name;
        this.alpha2 = alpha2;
        this.alpha3 = alpha3;
        this.numericCode = numericCode;
        this.flag = flag;
        this.officialName = officialName;
        this.commonName = commonName;
    }

    public String getName() {
        return name;
    }

    public String getLocalName() {
        if (localName == null) {
            localName = translator.translate("3166-1", name);
        }

        return localName;
    }

    public String getAlpha2() {
        return alpha2;
    }

    public String getAlpha3() {
        return alpha3;
    }

    public String getNumericCode() {
        return numericCode;
    }

    public String getFlag() {
        return flag;
    }

    public String getOfficialName() {
        return officialName;
    }

    public String getCommonName() {
        return commonName;
    }
}

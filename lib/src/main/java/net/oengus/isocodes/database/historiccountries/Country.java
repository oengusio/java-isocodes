package net.oengus.isocodes.database.historiccountries;

import net.oengus.isocodes.translation.ITranslator;

public class Country {

    private final ITranslator translator;
    private final String name;
    private final String alpha4;
    private final String alpha3;
    private final String alpha2;
    private final String withdrawalDate;
    private final String numericCode;

    private String localName;

    public Country(ITranslator translator, String name, String alpha4, String alpha3, String alpha2, String withdrawalDate, String numericCode) {
        this.translator = translator;
        this.name = name;
        this.alpha4 = alpha4;
        this.alpha3 = alpha3;
        this.alpha2 = alpha2;
        this.withdrawalDate = withdrawalDate;
        this.numericCode = numericCode;
    }

    public String getName() {
        return name;
    }

    public String getLocalName() {
        if (localName == null) {
            localName = translator.translate("3166-3", name);
        }

        return localName;
    }

    public String getAlpha4() {
        return alpha4;
    }

    public String getAlpha3() {
        return alpha3;
    }

    public String getAlpha2() {
        return alpha2;
    }

    public String getWithdrawalDate() {
        return withdrawalDate;
    }

    public String getNumericCode() {
        return numericCode;
    }
}
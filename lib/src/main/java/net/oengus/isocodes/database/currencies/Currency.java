package net.oengus.isocodes.database.currencies;

import net.oengus.isocodes.translation.ITranslator;

public class Currency {

    private final ITranslator translator;
    private final String name;
    private final String letterCode;
    private final String numericCode;

    private String localName;

    public Currency(ITranslator translator, String name, String letterCode, String numericCode) {
        this.translator = translator;
        this.name = name;
        this.letterCode = letterCode;
        this.numericCode = numericCode;
    }

    public String getName() {
        return name;
    }

    public String getLocalName() {
        if (localName == null) {
            localName = translator.translate("4217", name);
        }

        return localName;
    }

    public String getLetterCode() {
        return letterCode;
    }

    public String getNumericCode() {
        return numericCode;
    }
}
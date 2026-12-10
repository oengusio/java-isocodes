package net.oengus.isocodes.database.scripts;

import net.oengus.isocodes.translation.ITranslator;

public class Script {

    private final ITranslator translator;
    private final String name;
    private final String alpha4;
    private final String numericCode;

    private String localName;

    public Script(ITranslator translator, String name, String alpha4, String numericCode) {
        this.translator = translator;
        this.name = name;
        this.alpha4 = alpha4;
        this.numericCode = numericCode;
    }

    public String getName() {
        return name;
    }

    public String getLocalName() {
        if (localName == null) {
            localName = translator.translate("15924", name);
        }

        return localName;
    }

    public String getAlpha4() {
        return alpha4;
    }

    public String getNumericCode() {
        return numericCode;
    }
}
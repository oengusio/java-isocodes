package net.oengus.isocodes.database.subdivisions;

import net.oengus.isocodes.translation.ITranslator;

public class Subdivision {

    private final ITranslator translator;
    private final String name;
    private final String code;
    private final String type;
    private final String parent;

    private String localName;

    public Subdivision(ITranslator translator, String name, String code, String type, String parent) {
        this.translator = translator;
        this.name = name;
        this.code = code;
        this.type = type;
        this.parent = parent;
    }

    public String getName() {
        return name;
    }

    public String getLocalName() {
        if (localName == null) {
            localName = translator.translate("3166-2", name);
        }

        return localName;
    }

    public String getCode() {
        return code;
    }

    public String getType() {
        return type;
    }

    public String getParent() {
        return parent;
    }
}
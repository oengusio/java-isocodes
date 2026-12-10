package net.oengus.isocodes.database.languages;

import net.oengus.isocodes.translation.ITranslator;

public class Language {

    public enum Scope {
        COLLECTIVE("C"),
        INDIVIDUAL("I"),
        LOCAL("L"),
        MACROLANGUAGE("M"),
        SPECIAL("S");

        private final String code;

        Scope(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }

        public static Scope fromCode(String code) {
            for (Scope scope : values()) {
                if (scope.code.equals(code)) {
                    return scope;
                }
            }

            throw new IllegalArgumentException("Unknown scope code " + code);
        }
    }

    public enum Type {
        ANCIENT("A"),
        CONSTRUCTED("C"),
        EXTINCT("E"),
        HISTORICAL("H"),
        LIVING("L"),
        SPECIAL("S");

        private final String code;

        Type(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }

        public static Type fromCode(String code) {
            for (Type type : values()) {
                if (type.code.equals(code)) {
                    return type;
                }
            }

            throw new IllegalArgumentException("Unknown type code " + code);
        }
    }

    private final ITranslator translator;
    private final String name;
    private final String alpha3;
    private final Scope scope;
    private final Type type;
    private final String invertedName;
    private final String alpha2;

    private String localName;

    public Language(ITranslator translator, String name, String alpha3, Scope scope, Type type, String invertedName, String alpha2) {
        this.translator = translator;
        this.name = name;
        this.alpha3 = alpha3;
        this.scope = scope;
        this.type = type;
        this.invertedName = invertedName;
        this.alpha2 = alpha2;
    }

    public String getName() {
        return name;
    }

    public String getLocalName() {
        if (localName == null) {
            localName = translator.translate("639-3", name);
        }

        return localName;
    }

    public String getAlpha3() {
        return alpha3;
    }

    public Scope getScope() {
        return scope;
    }

    public Type getType() {
        return type;
    }

    public String getInvertedName() {
        return invertedName;
    }

    public String getAlpha2() {
        return alpha2;
    }
}
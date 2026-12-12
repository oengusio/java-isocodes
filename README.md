# Proper ISO code support in java

Basically a rewrite of [php-isocodes](https://github.com/sokil/php-isocodes) in java cuz I like how that library works.


TODO: linting library (pmd probably)

<!-- TOC -->
* [ISO Standards](#iso-standards)
* [Installation](#installation)
  * [Installing the database](#installing-the-database)
* [Basic usage](#basic-usage)
  * [Debian `iso-codes` mode](#debian-iso-codes-mode)
  * [php-isocodes mode](#php-isocodes-mode)
* [Translation drivers](#translation-drivers)
<!-- TOC -->

# ISO Standards

* **ISO 3166-1**: Country codes (alpha-2, alpha-3, numeric)
* **ISO 3166-2**: Principal subdivisions (e.g., provinces or states) of all countries coded in ISO 3166-1
* **ISO 3166-3**: Historic countries (alpha-2, alpha-3, alpha-4, numeric)
* **ISO 15924**: Scripts
* **ISO 4217**: Currencies
* **ISO 639-3**: Languages

# Installation

TODO: upload this repo to maven central or something

```kotlin
dependencies {
    implementation("net.oengus:java-isocodes:{VERSION}")
}
```

## Installing the database

Since this is a rewrite of php-isocodes you can just use composer and install

* [sokil/php-isocodes-db-only](https://github.com/sokil/php-isocodes-db-only) - if you do not need internationalisation, use
  this library. Database already inside. To update database just periodically update this library.
* (translations not supported yet) [sokil/php-isocodes-db-i18n](https://github.com/sokil/php-isocodes-db-i18n) - if you need internationalisation, use
  this library. Database and messages already inside. To update database
  just periodically update this library.)

Via the default database adapter.

Alternatively, the `DebianISOCodesAdapter` is available so you can just `apt install iso-codes`.

# Basic usage

See it in use at the Oengus backend: https://github.com/oengusio/oengusio/blob/master/src/main/java/app/oengus/adapter/rest/dto/validation/country/CountryCodeConstraintValidator.java

## Debian `iso-codes` mode

```java
import net.oengus.isocodes.IsoCodesFactory;
import net.oengus.isocodes.database.adapter.impl.DebianISOCodesAdapter;
import java.nio.file.Path;

final var factory = new IsoCodesFactory(new DebianISOCodesAdapter());

// Or if your package is installed in a different location from the default
final var databaseBaseDir = Path.of("/var/some/path");
final var factoryCustomDir = new IsoCodesFactory(new DebianISOCodesAdapter(databaseBaseDir));
```

## php-isocodes mode

```java
import net.oengus.isocodes.IsoCodesFactory;
import net.oengus.isocodes.database.adapter.impl.PhpISOCodesAdapter;
import java.nio.file.Path;

final var databaseBaseDir = Path.of("/var/isocodes");

final var factory = new IsoCodesFactory(new PhpISOCodesAdapter(databaseBaseDir));
```

# Translation drivers

Not currently supported

# Password Generator

[![License](badges/license-mit.svg)](LICENSE)
![Java](badges/java-25.svg)
![Kotlin](badges/kotlin-2.5.0.svg)

Simple password generator for desktop platforms like OS X, Linux or Windows.

![screenshot](docs/screenshot.png)

## Presets

There are several presets called by the corresponding menu item:

| Preset | Upper Case | Lower Case | Digits | Symbols | Length |
|--------|------------|------------|--------|---------|--------|
| Long   | X          | X          | X      | X       | 32     |
| Medium | X          | X          | X      | X       | 16     |
| UNIX   | X          | X          | X      | X       | 8      |
| PIN    |            |            | X      |         | 4      |

## Ambiguous Letters

This options excludes characters that may look confusing depending on font: 'I', 'l', 'O'.

## Build

Set ```JAVA_HOME``` to JDK 25+.

```shell
./gradlew clean build
```

## Run

```shell
./gradlew run
```

## Custom Run-Time Image

```shell
./gradlew jlink
```

Run-time image will be found in ```build/jlink``` directory.

## Binary Packages

```shell script
./gradlew jpackage
```

Installation packages will be found in ```build/dist``` directory.

### Linux

```shell
./gradlew distTarGz
```

```build``` directory will contain an archive `password-generator-${project.version}-linux-x86_64.tar.gz` with the
folowing structure:

```text
password-generator-${project.version}/
├── password-generator.sh
├── bin/
└── lib/
```

## Support

There is no support for this application.

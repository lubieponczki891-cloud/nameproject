BUDOWANIE JARA (Fabric 1.21.11, Java 21)

Opcja A - bez instalowania czegokolwiek (GitHub):
 1. Zrob konto na github.com, utworz nowe repo i wgraj tam CALA zawartosc tego folderu
    (razem z ukrytym folderem .github).
 2. Wejdz w zakladke Actions -> "build" -> poczekaj ~2 min.
 3. Na dole przebiegu pobierz artefakt "nameproject-jar" -> w srodku jest nameproject-1.0.0.jar.

Opcja B - lokalnie:
 1. Zainstaluj JDK 21 i Gradle 9.2.1.
 2. W tym folderze: gradle build
 3. Jar: build/libs/nameproject-1.0.0.jar

Wrzuc jar do .minecraft/mods razem z Fabric API 0.141.1+1.21.11.
